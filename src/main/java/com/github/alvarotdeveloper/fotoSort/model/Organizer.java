package com.github.alvarotdeveloper.fotoSort.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Stream;
import com.drew.imaging.ImageMetadataReader;
import com.drew.imaging.ImageProcessingException;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifSubIFDDirectory;

public class Organizer {

	private final String GITHUB_FILE_URL = "/config.properties";
	private final String ORIGINAL_CSV_FILE_PATH = "/extensions.txt";
	private final String NAME_FILE_WORKING_CSV = "extensions.txt";
	private final String APP_NAME = ".FotoSort";
	private final String WHATSAPP_REGEX = "^IMG-\\d{8}-WA\\d{4}\\.[a-zA-Z]+$";
	private File csvFile;
	private File appFolder;
	private String userHomePath;
	private Set<String> photoExtension;

	public Organizer() {
		this.userHomePath = System.getProperty("user.home");
		this.appFolder = new File(this.userHomePath, this.APP_NAME);
		this.csvFile = new File(this.appFolder, this.NAME_FILE_WORKING_CSV);
		this.photoExtension = new HashSet<String>();
		this.checkingTXTFile();
	}

	public void sortPhotos(String pathFolder) {
		try (Stream<File> sToSort = this.openStreamFolder(pathFolder)) {
			sToSort.forEach(x -> this.movePhotos(x));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public long getNumberPhotos(String pathFolder) {
		long numberPhotos = 0;
		try (Stream<File> sNumber = this.openStreamFolder(pathFolder)) {
			numberPhotos = sNumber.count();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return numberPhotos;
	}

	public Stream<File> openStreamFolder(String pathFolder) throws IOException {
		return Files.list(Paths.get(pathFolder)).map(x -> x.toFile()).filter(x -> this.checkExtension(x));
	}

	private boolean checkExtension(File f) {
		String extension = f.getName().substring(f.getName().lastIndexOf(".") + 1);
		return this.photoExtension.contains(extension);
	}

	public void movePhotos(File photo) {
		String pathFolder = photo.getParent();
		String nameNewFolder = "";
		try {
			Metadata mdata = ImageMetadataReader.readMetadata(photo);
			Date realDate = null;
			SimpleDateFormat correctFormat = new SimpleDateFormat("yyyy-MM");

			if (mdata.containsDirectoryOfType(ExifSubIFDDirectory.class)) {
				ExifSubIFDDirectory originalDate = mdata.getFirstDirectoryOfType(ExifSubIFDDirectory.class);
				realDate = originalDate.getDate(ExifSubIFDDirectory.TAG_DATETIME_ORIGINAL);
			}

			if (realDate != null) {
				nameNewFolder = correctFormat.format(realDate);
			} else if (this.isWhatsAppPhoto(photo)) {
				nameNewFolder = this.nameFolderPhotoWhatsApp(photo);
			} else {
				nameNewFolder = this.nameFolderByLastModified(photo);
			}

			File folder = new File(pathFolder, nameNewFolder);
			if (!folder.exists()) {
				folder.mkdir();
			}
			File photoMoved = new File(folder, photo.getName());
			Files.move(photo.toPath(), photoMoved.toPath());
		} catch (ImageProcessingException | IOException e) {
			e.printStackTrace();
		}
	}

	private boolean isWhatsAppPhoto(File photo) {
		if (photo.getName().matches(this.WHATSAPP_REGEX)) {
			return true;
		}
		return false;
	}

	private String nameFolderPhotoWhatsApp(File photo) {
		return photo.getName().substring(4, 8) + "-" + photo.getName().substring(8, 10);
	}

	private String nameFolderByLastModified(File photo) {
		Instant instantAux = Instant.ofEpochMilli(photo.lastModified());
		LocalDate lastModifiedDate = instantAux.atZone(ZoneId.systemDefault()).toLocalDate();
		DateTimeFormatter cleanFormat = DateTimeFormatter.ofPattern("yyyy-MM");
		return lastModifiedDate.format(cleanFormat);
	}

	private void checkingTXTFile() {
		if (!this.appFolder.exists()) {
			this.appFolder.mkdir();
		}
		if (!this.csvFile.exists()) {
			this.extractOriginalCSV();
		}
		if (this.hasInternetConnection()) {
			this.downLoadLastCSV();
		}
		this.loadFromExtensions(this.csvFile.getAbsolutePath());
	}

	private void extractOriginalCSV() {
		try (InputStream in = Organizer.class.getResourceAsStream(this.ORIGINAL_CSV_FILE_PATH)) {
			Files.copy(in, this.csvFile.toPath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private boolean hasInternetConnection() {
		try {
			URL url = URI.create("http://www.google.com").toURL();
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("HEAD");
			connection.setConnectTimeout(2500);
			connection.setReadTimeout(2500);
			int responseCode = connection.getResponseCode();
			connection.disconnect();
			return (responseCode == HttpURLConnection.HTTP_OK);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private void downLoadLastCSV() {
		try (InputStream in = this.readURLFile("app.url.download").openStream()) {
			Files.copy(in, this.csvFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void loadFromExtensions(String path) {
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line = "";
			while ((line = br.readLine()) != null) {
				this.photoExtension.add(line);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private URL readURLFile(String key) throws MalformedURLException {
		Properties p = new Properties();
		String url = "";
		try (InputStream in = this.getClass().getResourceAsStream(this.GITHUB_FILE_URL)) {
			p.load(in);
			url = p.getProperty(key);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		return URI.create(url.trim()).toURL();
	}

	private long getGitHubLastModified() {
		long lastModification = 0;
		try {
			HttpURLConnection connection = (HttpURLConnection) this.readURLFile("app.url.api").openConnection();
			connection.setRequestMethod("HEAD");
			connection.setConnectTimeout(3000);
			lastModification = connection.getLastModified();
			connection.disconnect();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return lastModification;
	}

}

# FotoSort

It's a simple app to sort photos in a folder. 


## How does it work? 

It's a portable app. Just open it and select the folder that you would like to sort. The app will make a folder with the year and month of the file's metadata and move them inside.

The app displays "COMPLETED!" when it finishes. 


## Development

It was developed with **Java 21**. I used the Model-View-Controller pattern for the structure and JavaFX for the graphical interface.


## Troubleshooting

The first problem that I found was reading photo metadata. I had to categorize them into three types: 

1) Camera photos. <br>
These files have metadata and you find all the details about the shot like the file name, date, shutter speed, aperture, ISO, etc. So, this app can read this information and sort them. 

2) Whatsapp photos. <br>
In this case, there is no metadata because it is deleted to reduce the file size when you send them. Therefore, how does the app know the date? The default name of Whatsapp photos has the following pattern: IMG_yyyymmdd_WA. <br>
Thanks to this name, the app can determine the year and the month. Unfortunately, this date doesn't mean that it is the real date but, if you transfer the Whatsapp photos folder to your computer and use FotoSort, then the app makes a folder with the last modified date. So, with the name label mentioned, FotoSort can sort with an approximate date. 

3) Screenshots or any photos downloaded from the web. <br>
Every computer generates file names using different patterns. It's very possible that any downloaded photo has a different name. So, in this case, the app uses the last modification date to process them.

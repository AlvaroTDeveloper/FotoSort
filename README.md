# FotoSort

It's a simple app to sort photos in a folder. 


## How does it work? 

It's a portable app. Just open and select the folder that you would like to sort. The app will make a folder with the year and month of the file's metadata and move it inside.

The app show you COMPLETED! when she finishes. 


## Development

It was developed with **Java 21**. I used the Model-View-Controller pattern for the structure and Java FX for the graphic interface.


## Troubleshooting

The first problem that I found was to read the metadata's photo. I need to do a classification of three types: 

1) Camera's photos. <br>
This files have metadata and you find every data about the shot like the name's file, date, shutter, aperture, ISO, etc. So, this app can read this information and sort. 

2) Whatsapp's photos. <br>
In this case, there aren't metadata because it is deleted to reduce the file's size when you sent it. Therefore, How does the app know the date? The default name of the Whatsapp's photo has the next pattern: IMG_yyyymmdd_WA. <br>
Thanks this name, the app can know the year and the month. Unfortunately, this date doesn't means that it is the real date but, if you transfer the Whatsapp's photos folder to your computer and use FotoSort, then the app makes a folder with last modified date. So, with the name label mentioned, FotoSort can sort with a approximate date. 

3) Snapshot or any photo downloaded of web. <br>
 Every computer make this label name any pattern and it's very possible that any downloaded photo has a different name. So, in this case, the app reads the last modification date to make the process.
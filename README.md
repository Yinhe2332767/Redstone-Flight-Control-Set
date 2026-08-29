Open source & issues here. For downloads, please go to curseforge / modrinth. 

CourseForge: https://www.curseforge.com/minecraft/mc-mods/redstone-flight-control-set  
Modrinth: https://modrinth.com/mod/redstone-flight-control-set

Tutorial video (CN, EN sub): https://www.bilibili.com/video/BV1t58X6BEow  

**Quick tutorial of how to make a control system:  **  
The core of this mod (when used for flight control) is nothing but how to get redstone signal into and out of a PID controller chip.  
The graph below represents the most basic form of data flow: sensor -> input-er (sometimes skipped) -> PIDer -> output-er -> link to flaps, trusters, etc  
<img width="2560" height="1494" alt="simple demo" src="https://github.com/user-attachments/assets/1d595f5b-67c7-4b77-8af3-de77b98ea154" />  
Where the "redstone signal" becomes negative-able ([-15,15]) after passing the input, and only revert to normal RS after the output. The internal signal can trim and output to vanilla redstone, but the output is probably not what you are expecting.  
Cross-PIDer and S-PIDer are provided for convinience. Each capable of skipping the input when you are PID-ing 1 axle and 2 axis.  
Also provides blocks for analog +-, raw PWM, oscillation detection and so on. 

Here are a few example aircrafts (Sable blueprint): https://drive.google.com/drive/folders/1ajKF2VKwxN3FypMLsWjxlRzUkFuQGLbz?usp=sharing  
CN warning - Please be ready to use a translator / just take a look at raw circuits  
Full list of mods they used:  
1. this (1.4.0)
2. Create (6.0.10) & Aeronautics Boundled (1.3.0)
3. Create Propulsion (1.1.4)
4. Compact Flap (1.0.4.1)

Preview Pic: (Character from Yes Steve Model) 
<img width="2560" height="1494" alt="sample aircrafts" src="https://github.com/user-attachments/assets/f709cabb-4503-4dc7-89fc-932437dcf195" />

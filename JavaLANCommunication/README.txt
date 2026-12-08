Java LAN Chat Application

FILES
- TCPServer.java: server; accepts multiple clients and broadcasts messages.
- TCPClient.java: client; sends typed messages and receives messages continuously.

IMPORTANT
1. All computers must be connected to the same Wi-Fi/LAN.
2. On every client PC, open TCPClient.java and set SERVER_IP to the server PC's
   current IPv4 address (run ipconfig on the server PC; use its Wi-Fi IPv4).
3. Allow Java through Windows Firewall on Private networks if prompted.

SERVER COMPUTER (Member 1)
Open PowerShell in this folder and run:
    javac TCPServer.java
    java TCPServer

Keep the server terminal open.

CLIENT COMPUTERS (Members 2 and 3)
Open PowerShell in this folder and run:
    javac TCPClient.java
    java TCPClient

Enter a name when prompted. Type messages and press Enter.
Type /quit to leave.

Messages are broadcast to all OTHER connected clients through the server.
The sender does not receive their own message.

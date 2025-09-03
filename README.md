# 🌍 CityInfo – Java Swing Application for City Navigation
> 🗺️ *A smart city guide that helps tourists and locals explore services with ease.*
>
> 
> **CityInfo** is a **Java desktop application** that helps newcomers, tourists, and locals quickly access information about essential city services.  
The app supports **role-based login**:  

- 👨‍💼 **Admin** → Can add, delete, and manage data (Hotels, Restaurants, ATMs, Hostels, etc.)  
- 🙋 **User** → Can browse and view the information in a clean, read-only dashboard
 ## 💡 Features
-  Role-based login (Admin/User)  
-  Admin Panel to **add/delete/manage** data  
-  User Dashboard to **browse city services**  
-  Modular design for each service (Hotels, Hostels, Restaurants, Education, ATMs, Hospitals)  
-  Neat GUI built with **Java Swing**  
-  Welcome Screen as the entry point
  
 ## 🏗️ Tech Stack

**Frontend:**  
- Java Swing  
- AWT (for UI components)  

**Backend:**  
- Java (JDK 1.8+)  
- MySQL (via XAMPP)  

**Database Connectivity:**  
- JDBC (Java Database Connectivity)  
- MySQL Connector/J (`mysql-connector-j-9.4.0.jar`)  

**Development Environment:**  
- Visual Studio Code (VS Code)  
- Command Line (javac / java)
## 📁 Project Structure
 ```sh
CityInfo/
│
├── auth/ # Authentication module
│ ├── Login.java # Login logic
│ ├── Register.java # User registration
│ ├── WelcomeScreen.java # Entry screen with options
│ ├── Login.class
│ ├── Register.class
│ ├── WelcomeScreen.class
│ ├── WelcomeScreen$1.class
│ └── WelcomeScreen$2.class
│
├── dashboard/ # Dashboards for roles
│ ├── AdminDashboard.java # Admin interface
│ ├── UserDashboard.java # User interface
│ ├── AdminDashboard.class
│ ├── UserDashboard.class
│ ├── UserDashboard$1.class
│ └── UserDashboard$CityInfo.class
│
├── db/ # Database connection
│ ├── DBConnection.java
│ └── DBConnection.class
│
├── images/ # City images & resources
│ ├── bangalore.jpg
│ ├── chennai.jpg
│ ├── delhi.jpg
│ ├── hyderabad.jpg
│ ├── image.jpg
│ └── mumbai.jpg
│
├── lib/ # External libraries
│ └── mysql-connector-j-9.4.0.jar
│
├── modules/ # (reserved for service modules)
│
└── README.md # Project documentation

```
## 🗄️ Database Tables
- **users**(id, username, password, role)  
- **hotels**(id, name, address, phone, city)  
- **education**(id, name, type, address, city)  
- **hostels**(id, name, address, contact, city)  
- **atms**(id, bank_name, location, city)  
- **restaurants**(id, name, address, contact, city)  
- **hospitals**(id, name, address, contact, city)
## ⚙️ How to Run the Project

1. **Prerequisites**
   - Java JDK 1.8+ installed  
   - MySQL installed (via XAMPP or standalone)  
   - MySQL Connector/J **9.4.0** (must be placed inside the `lib/` folder)
   - create the above provided tables in database

   ⚠️ The project requires **mysql-connector-j-9.4.0.jar** specifically. Make sure the filename and version are exactly the same.

2. **Compile the Project**

   Open a terminal in the project root folder (`city-info-project`) and run:

   ```sh
   javac -cp ".;lib\mysql-connector-j-9.4.0.jar" auth\*.java dashboard\*.java db\*.java modules\*.java

2. **Run the Application**

  After successful compilation, run the main entry screen:
  
   ```sh
   java -cp ".;lib\mysql-connector-j-9.4.0.jar" auth.WelcomeScreen
```
---

## 🖼️ Screenshots  

<img width="980" height="724" alt="Screenshot 2025-09-03 235012" src="https://github.com/user-attachments/assets/1ef5035e-941c-4a40-93d1-f4d529e7777c" />

<img width="375" height="367" alt="image" src="https://github.com/user-attachments/assets/2bd4278a-3c61-454a-9126-7e42155d545d" />

<img width="608" height="356" alt="Screenshot 2025-09-03 235037" src="https://github.com/user-attachments/assets/022ec4b7-8cff-4378-be6a-198dcc6e2737" />

<img width="722" height="490" alt="Screenshot 2025-09-03 235048" src="https://github.com/user-attachments/assets/6855c5c1-d731-4b9c-a082-00a9904a2ce6" />

<img width="737" height="492" alt="Screenshot 2025-09-03 235519" src="https://github.com/user-attachments/assets/f0e223fd-0af7-40ad-bf74-5c13a6f25181" />

<img width="737" height="479" alt="Screenshot 2025-09-03 235101" src="https://github.com/user-attachments/assets/9e062ed0-50a3-4202-b52f-77b0addce03b" />

<img width="730" height="489" alt="Screenshot 2025-09-03 235113" src="https://github.com/user-attachments/assets/9b8364f2-aa5b-4d95-98b2-be47fe51a3f3" />

<img width="989" height="741" alt="Screenshot 2025-09-04 000258" src="https://github.com/user-attachments/assets/2a8072c6-15e5-498e-b534-294e0c6591be" />

<img width="985" height="731" alt="Screenshot 2025-09-04 000348" src="https://github.com/user-attachments/assets/d9fd5810-2db6-420b-a55c-82e3a18d581b" />

<img width="982" height="736" alt="Screenshot 2025-09-04 000331" src="https://github.com/user-attachments/assets/aca87f97-e70b-49e3-bfbf-18d6b4de1368" />

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!  










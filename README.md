# BidCenter-Online-Auction-and-Bidding_Feb_2025
 BidCentre is a full-stack web application that facilitates real-time online auctions. This project enables users to explore, participate in, and manage auctions in a seamless, secure, and interactive way.

Features
Landing Page
- Welcomes users with a clean interface and the motto: "Discover, Bid and Win".
- Navigation to explore auctions and learn more about the platform.

Explore Auctions
- View auctions categorized by status:
  - Live Auctions
  - Upcoming Auctions
  - Closed Auctions
- Filtered using real-time timestamps.

Top Bids
- Displays real-time high bids with:
  - Auction ID
  - User ID
  - Timestamp of the bid

User Roles
Admin
- View Auctions (Live, Closed, Upcoming)
- Create New Auction with:
  - Title
  - Description
  - Bid Amount
  - Category
  - Start/End Time
- View Top Bids sorted by bid amount
- Manage Profile:
  - Edit Profile
  - Reset Password
  - Delete Account

Regular User
- Explore and Participate in Auctions
- Live Bidding enabled for current auctions
- Profile Management:
  - Edit Profile
  - Reset Password
  - Delete Account
- Access About Us, FAQs, Privacy Policy, and Terms & Conditions

Tech Stack
 Frontend
- HTML5, CSS3, JavaScript
- Bootstrap 5 for responsive design

 Backend
- Node.js with Express.js
- MongoDB for NoSQL database operations
- RESTful API structure
- JWT for user authentication and role-based access control


📁 Folder Structure
📦 bidcentre/ ┣ 📂 backend/ ┃ ┣ 📜 server.js ┃ ┣ 📂 routes/ ┃ ┣ 📂 controllers/ ┃ ┣ 📂 models/ ┃ ┣ 📂 config/ ┗ 📂 frontend/ ┣ 📜 index.html ┣ 📂 css/ ┣ 📂 js/ ┣ 📂 images/

Installation
1. Clone the Repository
   ```bash
   git clone https://github.com/yourusername/BidCentre.git
   cd BidCentre
   
2. Backend Setup
    cd backend
    npm install
    npm start

3. Frontend Setup Simply open index.html in your browser or use a local server:
    cd frontend
    npx live-server

4. MongoDB Setup Ensure MongoDB is installed and running locally, or update the MongoDB URI in config/db.js.

Future Enhancements
a. Add payment gateway integration

b. Add SMS/email notifications

c. Add bidding timer and history

d. Improve bidding concurrency with WebSockets

e. Admin dashboard analytics

Acknowledgments
- We thank the presentation panel for giving us this opportunity to showcase our work. Special thanks to the mentors and reviewers for their insights throughout the development process.

Demo Statement (Presentation Ending)
- So, this was all about our website BidCentre where we implemented a complete online bidding and auction system with real-time features for both users and admins. I conclude by saying that the presentation has ended. Please feel free to move to the Q&A part if you have any questions.

5. License








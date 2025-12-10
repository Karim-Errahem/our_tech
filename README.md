# OurTech - E-Commerce Platform for Tech Products

OurTech is a modern, full-stack e-commerce application designed for buying and selling technology products. It features a responsive React-based frontend built with Next.js, a robust Spring Boot backend with RESTful APIs, and a PostgreSQL database hosted on Supabase. The platform supports user authentication, product browsing, shopping cart, wishlist, order management, and contact forms.

**Note:** The admin panel for managing products, orders, and users is currently under development and will be available in a future update (coming soon).

## Features

- **User Authentication**: Secure login and registration with password hashing (BCrypt).
- **Product Catalog**: Browse, search, and view detailed product information with multiple images and 3D models.
- **Shopping Cart**: Add/remove items, manage quantities, and proceed to checkout.
- **Wishlist**: Save favorite products for later.
- **Order Management**: View order history and track statuses.
- **Contact Form**: Send messages to support (requires authentication).
- **Responsive Design**: Optimized for desktop and mobile devices with dark mode support.
- **3D Product Models**: Integrated with Google's Model Viewer for immersive product previews.
- **Search and Filtering**: Real-time product search and order filtering.
- **Backend Logging**: In-memory log buffer for debugging API responses.

## Frontend

The frontend is built with Next.js, providing a fast, server-side rendered experience. It includes the following key pages:

- **Home (/home)**: Hero section with 3D product model, rotating slogans, and featured products.
- **Products (/product)**: Product catalog with search, filtering, and quick view modals.
- **Orders (/orders)**: User order history with filtering by status.
- **Wishlist (/whish)**: Saved products with options to add to cart or remove.
- **Contact (/contact)**: Form to send messages to support (requires login).
- **Login/Register**: Authentication forms for user access.

Navigation is handled via a header component with links to these pages. The UI uses Tailwind CSS for styling and shadcn/ui for components, ensuring a modern and accessible interface.

## Tech Stack

### Frontend
- **Framework**: Next.js (React-based)
- **Styling**: Tailwind CSS
- **UI Components**: Custom components with shadcn/ui
- **3D Rendering**: @google/model-viewer
- **State Management**: React hooks and context
- **Authentication**: Custom auth utilities

### Backend
- **Framework**: Spring Boot (Java)
- **Database**: PostgreSQL (via Supabase)
- **ORM**: JPA/Hibernate
- **Security**: BCrypt for password hashing
- **Logging**: SLF4J with in-memory buffer
- **CORS**: Configured for frontend-backend communication

### Database
- **Provider**: Supabase (PostgreSQL)
- **Tables**: Users, Products, Cart, Wishlist, Orders, Messages, Admins

## Prerequisites

Before running the project, ensure you have the following installed:

- **Node.js** (v18 or higher) and **npm** or **yarn**
- **Java** (JDK 17 or higher)
- **Maven** (for building the Spring Boot app)
- **PostgreSQL** client (optional, for local testing; the app uses Supabase by default)
- **Git** (for cloning the repository)

## Installation and Setup

1. **Clone the Repository**:
   ```bash
   git clone <repository-url>
   cd OurTech
   ```

2. **Backend Setup**:
   - Navigate to the backend directory:
     ```bash
     cd backendourtech
     ```
   - Ensure the `application.properties` file is configured with your Supabase credentials (already set in the provided file).
   - Build and run the Spring Boot application:
     ```bash
     mvn clean install
     mvn spring-boot:run
     ```
   - The backend will start on `http://localhost:8081`.

3. **Frontend Setup**:
   - Navigate to the frontend directory:
     ```bash
     cd ../ourtech
     ```
   - Install dependencies:
     ```bash
     npm install
     # or
     yarn install
     ```
   - Start the development server:
     ```bash
     npm run dev
     # or
     yarn dev
     ```
   - The frontend will start on `http://localhost:3000`.

4. **Database**:
   - The app connects to a Supabase PostgreSQL instance. If you need to set up locally, import the schema from `bd.sql` into a local PostgreSQL database and update `application.properties` accordingly.
   - Seed data is automatically added for products if the database is empty.

## Running the Application

- **Frontend**: Open `http://localhost:3000` in your browser. Navigate through pages like Home, Products, Orders, Wishlist, and Contact.
- **Backend**: APIs are available at `http://localhost:8081/api/...`. Use tools like Postman for testing.
- **Full App**: Ensure both servers are running. The frontend will proxy API calls to the backend.

## API Endpoints

### User Management
- `POST /api/users` - Register a new user
- `POST /api/users/login` - User login
- `GET /api/users/{id}` - Get user details

### Products
- `GET /api/products` - Get all products
- `GET /api/products/search?name={query}` - Search products
- `GET /api/products/logs` - Get server logs

### Cart
- `POST /api/cart` - Add item to cart
- `GET /api/cart/user/{userId}` - Get user's cart
- `DELETE /api/cart/user/{userId}` - Clear user's cart
- `DELETE /api/cart/{id}` - Remove item from cart

### Wishlist
- `POST /api/wishlist` - Add item to wishlist
- `GET /api/wishlist/user/{userId}` - Get user's wishlist
- `DELETE /api/wishlist/{id}` - Remove item from wishlist

### Orders
- `POST /api/orders` - Create an order
- `GET /api/orders/user/{userId}` - Get user's orders

### Messages
- `POST /api/messages` - Send a message
- `GET /api/messages` - Get all messages
- `GET /api/messages/user/{userId}` - Get messages by user

### Admins (Coming Soon)
- Endpoints for admin login and management will be added.

## Database Schema

The database includes the following tables (see `bd.sql` for details):
- `users`: User accounts
- `products`: Product catalog with images
- `cart`: Shopping cart items
- `wishlist`: Saved products
- `orders`: Order history
- `messages`: Contact messages
- `admins`: Admin accounts (for future admin panel)

## Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/your-feature`.
3. Commit changes: `git commit -m 'Add your feature'`.
4. Push to the branch: `git push origin feature/your-feature`.
5. Open a pull request.

## License

This project is licensed under the MIT License. See the LICENSE file for details.

## Future Updates

- **Admin Panel**: A dedicated interface for admins to manage products, orders, and users (coming soon).
- **Payment Integration**: Support for real payment gateways.
- **Advanced Features**: Reviews, ratings, and notifications.

For questions or issues, please contact me . Enjoy building with OurTech! 

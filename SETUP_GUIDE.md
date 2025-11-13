# Swetlox Backend Setup Guide

## Prerequisites

### 1. Install Java 21
- Download Java 21 from: https://www.oracle.com/java/technologies/downloads/#java21
- Verify installation:
```bash
java -version
```

### 2. Install Maven (Optional - project includes mvnw)
- Download from: https://maven.apache.org/download.cgi
- Verify installation:
```bash
mvn -version
```

### 3. Install MongoDB
- Download MongoDB Community Server: https://www.mongodb.com/try/download/community
- Install MongoDB Compass (GUI): https://www.mongodb.com/try/download/compass
- Start MongoDB service:
```bash
# Windows
net start MongoDB

# Or use MongoDB Compass GUI to connect
```

## Configuration Setup

### 1. Create Environment Configuration File
Create a `.env` file in the project root with the following variables:

```env
# Email Configuration (Gmail)
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-app-specific-password

# JWT Secret (Generate a secure key)
JWT_SECRET=your-secure-jwt-secret-key

# OAuth2 - Google
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret

# OAuth2 - GitHub
GITHUB_CLIENT_ID=your-github-client-id
GITHUB_CLIENT_SECRET=your-github-client-secret

# Cloudinary (for image/video uploads)
CLOUDINARY_CLOUD_NAME=your-cloud-name
CLOUDINARY_API_KEY=your-api-key
CLOUDINARY_API_SECRET=your-api-secret

# MongoDB (if not using default)
MONGO_HOST=localhost
MONGO_PORT=27017
MONGO_DATABASE=dbswetlox_test
```

### 2. Update application.yml
Update the following fields in `src/main/resources/application.yml`:

```yaml
spring:
  mail:
    username: ${MAIL_USERNAME}
    password: ${MAIL_PASSWORD}

jwt:
  secret: ${JWT_SECRET}

oAuth2:
  github:
    clientId: ${GITHUB_CLIENT_ID}
    client-secret: ${GITHUB_CLIENT_SECRET}
  google:
    clientId: ${GOOGLE_CLIENT_ID}
    client-secret: ${GOOGLE_CLIENT_SECRET}

cloudinary:
  cloud_name: ${CLOUDINARY_CLOUD_NAME}
  api_key: ${CLOUDINARY_API_KEY}
  api_secret: ${CLOUDINARY_API_SECRET}
```

## How to Get Required Credentials

### Gmail App Password
1. Go to Google Account settings
2. Enable 2-factor authentication
3. Go to Security > App passwords
4. Generate an app-specific password for Mail

### Google OAuth2
1. Go to https://console.cloud.google.com/
2. Create a new project or select existing
3. Enable Google+ API
4. Create OAuth 2.0 credentials
5. Add redirect URI: `http://localhost:9000/swetlox/v1/auth/login/google`

### GitHub OAuth2
1. Go to GitHub Settings > Developer settings > OAuth Apps
2. Create a new OAuth App
3. Set Authorization callback URL: `http://localhost:9000/swetlox/v1/auth/login/github`

### Cloudinary
1. Sign up at https://cloudinary.com/
2. Get credentials from Dashboard

## Running the Application

### Step 1: Start MongoDB
```bash
# Make sure MongoDB is running on port 27017
mongod
```

### Step 2: Build the Project
```bash
# Using Maven Wrapper (Recommended)
./mvnw clean install

# Or using Maven
mvn clean install -DskipTests
```

### Step 3: Run the Application
```bash
# Using Maven Wrapper
./mvnw spring-boot:run

# Or using Maven
mvn spring-boot:run

# Or using Java directly
java -jar target/swetlox-0.0.1-SNAPSHOT.jar
```

### Step 4: Verify Application
- Application will start on: http://localhost:9000/swetlox
- Test endpoint: http://localhost:9000/swetlox/test (if available)

## API Endpoints

### Authentication
- `POST /swetlox/v1/auth/sign-up` - User registration
- `POST /swetlox/v1/auth/sign-in` - User login
- `GET /swetlox/v1/auth/otp/verify/{email}/{otp}` - OTP verification
- `GET /swetlox/v1/auth/oauth/login/{provider}` - OAuth login (google/github)

### Protected Endpoints (Require JWT Token)
- All endpoints under `/swetlox/v1/api/**` require authentication
- Add JWT token in header: `Authorization: Bearer <token>`

### Admin Endpoints
- All endpoints under `/swetlox/admin/v1/api/**` require ADMIN role

## Troubleshooting

### MongoDB Connection Issues
- Ensure MongoDB is running on port 27017
- Check if database `dbswetlox_test` exists
- Create database manually if needed:
```javascript
use dbswetlox_test
```

### Port Already in Use
- Change port in `application.yml`:
```yaml
server:
  port: 8080  # Change from 9000
```

### JVM Crash Logs
- Delete `hs_err_pid*.log` files
- Increase JVM memory if needed:
```bash
./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx2048m"
```

### Email Sending Issues
- Ensure Gmail app password is correct
- Check if "Less secure app access" is enabled (if not using app password)
- Verify SMTP settings in application.yml

## Development Tips

1. **Profile Management**: Application uses `dev` profile by default
2. **Hot Reload**: Add Spring DevTools dependency for auto-restart
3. **API Testing**: Use Postman or Insomnia for testing endpoints
4. **Database GUI**: Use MongoDB Compass to view/manage data
5. **Logging**: Check logs in console for debugging

## Next Steps

1. Set up frontend application (if available)
2. Configure production profile (`application-prod.yml`)
3. Set up CI/CD pipeline
4. Add API documentation (Swagger/OpenAPI)
5. Implement monitoring and logging

## Support

For issues, check:
- Application logs in console
- MongoDB connection status
- Network/firewall settings
- Java and Maven versions compatibility

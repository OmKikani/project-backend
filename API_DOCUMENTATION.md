# Swetlox API Documentation

## Base URL
```
http://localhost:9000/swetlox
```

## Authentication
Most endpoints require JWT authentication. Include the token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

## Public Endpoints (No Authentication Required)

### Health Check
- **GET** `/health`
  - Returns application health status
  - Response: `{ "status": "UP", "timestamp": "...", "database": "Connected" }`

- **GET** `/health/ping`
  - Simple ping endpoint
  - Response: `"pong"`

### Authentication

#### Sign Up
- **POST** `/v1/auth/sign-up`
  - Request Body:
    ```json
    {
      "fullName": "John Doe",
      "userName": "johndoe",
      "email": "john@example.com",
      "password": "Password123"
    }
    ```
  - Validation Rules:
    - Full name: 2-100 characters
    - Username: 3-50 characters, alphanumeric and underscore only
    - Email: Valid email format
    - Password: Min 6 chars, must contain uppercase, lowercase, and number

#### Sign In
- **POST** `/v1/auth/sign-in`
  - Request Body:
    ```json
    {
      "email": "john@example.com",
      "password": "Password123"
    }
    ```
  - Response: JWT token

#### Verify OTP
- **GET** `/v1/auth/otp/verify/{email}/{otp}`
  - Verifies email with OTP

## Protected Endpoints (Authentication Required)

### Posts

#### Create Post
- **POST** `/v1/api/post`
  - Content-Type: `multipart/form-data`
  - Form Data:
    - `visibility`: boolean (true/false)
    - `caption`: string
    - `file`: file (image/video)
  - Max file size: 1GB

#### Get User's Posts
- **GET** `/v1/api/post/get-post`
  - Query Params: `pageNum` (optional, default: 0)

#### Get Post by ID
- **GET** `/v1/api/post/{postId}`

#### Delete Post
- **DELETE** `/v1/api/post/{postId}`

#### Like Post
- **GET** `/v1/api/post/like/{postId}`

#### Comment on Post
- **POST** `/v1/api/post/comment`
  - Request Body:
    ```json
    {
      "postId": "...",
      "content": "Nice post!"
    }
    ```

#### Get Post Comments
- **GET** `/v1/api/post/comment/{postId}`

#### Bookmark Post
- **GET** `/v1/api/post/bookmark-post/{postId}`

#### Get Bookmarked Posts
- **GET** `/v1/api/post/bookmark-post`

### Reels

#### Create Reel
- **POST** `/v1/api/reel`
  - Content-Type: `multipart/form-data`
  - Form Data:
    - `visibility`: boolean
    - `caption`: string
    - `file`: video file

#### Get Reels
- **GET** `/v1/api/reel/load-reels/{pageNum}`

### Stories

#### Create Story
- **POST** `/v1/api/story`
  - Content-Type: `multipart/form-data`
  - Form Data:
    - `file`: image/video file

#### Get Stories
- **GET** `/v1/api/story`

### User Profile

#### Get Current User
- **GET** `/v1/api/user`

#### Update Profile
- **PUT** `/v1/api/user`
  - Request Body: User details to update

#### Search Users
- **GET** `/v1/api/user/search`
  - Query Params: `query` (search term)

#### Follow/Unfollow User
- **GET** `/v1/api/user/follow/{userId}`

### Messages

#### Send Message
- **POST** `/v1/api/message`
  - Request Body:
    ```json
    {
      "receiverId": "...",
      "content": "Hello!"
    }
    ```

#### Get Conversations
- **GET** `/v1/api/message/conversations`

## Error Responses

All errors follow this format:
```json
{
  "timestamp": "2024-11-09T23:30:00",
  "status": 400,
  "error": "Error Type",
  "message": "Detailed error message"
}
```

Common HTTP Status Codes:
- 200: Success
- 201: Created
- 400: Bad Request (validation errors, missing parameters)
- 401: Unauthorized (invalid/expired token)
- 404: Not Found
- 409: Conflict (e.g., user already exists)
- 413: Payload Too Large (file size exceeded)
- 500: Internal Server Error

## WebSocket Support

WebSocket endpoint for real-time features:
- Connect to: `ws://localhost:9000/swetlox/ws`
- Requires authentication token

## Rate Limiting

Currently no rate limiting is implemented. Consider adding for production.

## CORS

Allowed origins:
- http://localhost:3000
- http://localhost:3001
- http://localhost:5173
- http://localhost:5174

## Testing

Use the health endpoint to verify the API is running:
```bash
curl http://localhost:9000/swetlox/health
```

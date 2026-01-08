# Frontend Dockerfile - React application
FROM node:14-alpine AS build

WORKDIR /app

# Copy package files
COPY package.json package-lock.json* ./

# Install dependencies
RUN npm install

# Copy source code
COPY . .

# Build argument for API URL (used at build time)
ARG REACT_APP_API_URL=

# Set environment variable for build
ENV REACT_APP_API_URL=$REACT_APP_API_URL
ENV SKIP_PREFLIGHT_CHECK=true

# Build the application
RUN npm run build

# Production stage - serve with nginx
FROM nginx:alpine

# Copy custom nginx config
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Copy built assets from build stage
COPY --from=build /app/build /usr/share/nginx/html

# Expose port
EXPOSE 3000

# Start nginx
CMD ["nginx", "-g", "daemon off;"]

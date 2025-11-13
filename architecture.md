# Expense Tracker Architecture

```mermaid
graph TD
    A[Frontend - React.js] --> B[Backend API - Spring Boot]
    B --> C[MySQL Database]
    B --> D[Security - Spring Security]
    A --> E[Chart.js Visualization]
    
    subgraph Frontend
        A
        E
    end
    
    subgraph Backend
        B
        D
    end
    
    subgraph Data
        C
    end
    
    B --> F[User Controller]
    B --> G[Expense Controller]
    B --> H[Income Controller]
    B --> I[Report Controller]
    
    F --> J[User Service]
    G --> K[Expense Service]
    H --> L[Income Service]
    I --> M[Report Service]
    
    J --> N[User Repository]
    K --> O[Expense Repository]
    L --> P[Income Repository]
    
    N --> C
    O --> C
    P --> C
```
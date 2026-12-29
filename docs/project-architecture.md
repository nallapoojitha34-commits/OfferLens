# OfferLens – Project Architecture

## 1. Architecture Overview

OfferLens follows a three-layer architecture.

### Frontend – React.js
- Provides the user interface.
- Allows users to paste or upload job offers.
- Displays risk reports and verification checklists.

### Backend – Java + Spring Boot
- Receives offer details from the frontend.
- Analyzes the offer using predefined rules.
- Calculates risk indicators.
- Sends the analysis results to the frontend.

### Database – MySQL
- Stores application data when required.
- Stores user information and analysis history in future versions.

## 2. Application Flow

1. User opens the OfferLens website.
2. User pastes an internship or job offer.
3. Frontend sends the offer text to the backend.
4. Backend analyzes the offer.
5. Backend generates a risk assessment.
6. Frontend displays the results and verification checklist.

## 3. Project Folder Structure

```text
OfferLens/
│
├── frontend/
│
├── backend/
│
├── docs/
│   ├── problem-statement.md
│   ├── requirements.md
│   └── project-architecture.md
│
├── README.md
└── .gitignore
```

## 4. Development Approach

The project will be developed step by step.

1. Set up the frontend.
2. Set up the Spring Boot backend.
3. Develop offer analysis logic.
4. Connect frontend and backend.
5. Integrate the database.
6. Test the application.
7. Deploy the application.
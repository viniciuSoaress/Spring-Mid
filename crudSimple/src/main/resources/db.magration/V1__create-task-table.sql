CREATE TABLE task(
    id UUID PRIMARY KEY,
    content VARCHAR(255) NOT NULL,
    is_completed BOOLEAN NOT NULL,
)
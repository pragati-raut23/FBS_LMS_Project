
CREATE TABLE IF NOT EXISTS users (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  mobile VARCHAR(30) UNIQUE,
  password_hash VARCHAR(255),
  role VARCHAR(20) NOT NULL,
  otp_code VARCHAR(10),
  otp_expires_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS batches (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  trainer_id INTEGER REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS batch_students (
  batch_id INTEGER REFERENCES batches(id) ON DELETE CASCADE,
  student_id INTEGER REFERENCES users(id) ON DELETE CASCADE,
  PRIMARY KEY (batch_id, student_id)
);

CREATE TABLE IF NOT EXISTS sessions (
  id SERIAL PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  batch_id INTEGER REFERENCES batches(id),
  start_at TIMESTAMP,
  end_at TIMESTAMP,
  meeting_link VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS assignments (
  id SERIAL PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  batch_id INTEGER REFERENCES batches(id),
  session_id INTEGER REFERENCES sessions(id),
  unlocked BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS submissions (
  id SERIAL PRIMARY KEY,
  assignment_id INTEGER REFERENCES assignments(id),
  student_id INTEGER REFERENCES users(id),
  language VARCHAR(50),
  code TEXT,
  result TEXT,
  submitted_at TIMESTAMP
);

DROP TABLE IF EXISTS users;
CREATE TABLE users(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(150) NOT NULL,
    salt VARCHAR(150) NOT NULL
);

DROP TABLE IF EXISTS user_profiles;
CREATE TABLE user_profiles(
    id UUID PRIMARY KEY REFERENCES users (id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    name VARCHAR(150) NOT NULL
);

DROP TABLE IF EXISTS days;
CREATE TABLE days(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    day_date DATE NOT NULL UNIQUE,
    active_time_start TIME NOT NULL,
    active_time_end TIME NOT NULL,
    actual_active_time_start TIME,
    actual_active_time_end TIME
);

DROP TABLE IF EXISTS activities;
CREATE TABLE activities(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    activity_date DATE NOT NULL REFERENCES days (day_date) ON DELETE CASCADE,
    start_time TIME NOT NULL,
    end_time TIME,
    title VARCHAR(100) NOT NULL,
    note TEXT,
    main_activity_id UUID REFERENCES activities (id)
);

DROP TABLE IF EXISTS goals;
CREATE TABLE goals(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    title VARCHAR(100) NOT NULL,
    priority SMALLINT NOT NULL
);

DROP TABLE IF EXISTS tasks;
CREATE TABLE tasks(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    task_date DATE REFERENCES days (day_date) ON DELETE CASCADE,
    start_time TIME,
    end_time TIME,
--    time_zone ?,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    priority SMALLINT,
    pinned BOOL
);

DROP TABLE IF EXISTS voice_notes;
CREATE TABLE voice_notes(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    uri VARCHAR(150) NOT NULL,
    duration BIGINT NOT NULL,
    recorded_at TIMESTAMPTZ NOT NULL,
    activity_id UUID REFERENCES activities (id)
);
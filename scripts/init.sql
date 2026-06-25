DROP TABLE IF EXISTS activities;
CREATE TABLE activities(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    activity_date DATE NOT NULL REFERENCES days (day_date) ON DELETE CASCADE,
    start_time TIMETZ NOT NULL,
    end_time TIMETZ,
    title VARCHAR(100) NOT NULL,
    note TEXT,
    main_activity_id UUID REFERENCES activities (id)
);

DROP TABLE IF EXISTS days;
CREATE TABLE days(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    day_date DATE NOT NULL,
    active_time_start TIMETZ NOT NULL,
    active_time_end TIMETZ NOT NULL,
    actual_active_time_start TIMETZ,
    actual_active_time_end TIMETZ,
);

DROP TABLE IF EXISTS goals;
CREATE TABLE goals(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    title VARCHAR(100) NOT NULL,
    priority SMALLINT
);

DROP TABLE IF EXISTS tasks;
CREATE TABLE tasks(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    task_date DATE REFERENCES days (day_date) ON DELETE CASCADE,
    start_time TIMETZ,
    end_time TIMETZ,
    time_zone ?,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    priority SMALLINT,
    pinned BOOL
);

DROP TABLE IF EXISTS users;
CREATE TABLE users(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
--    first_name VARCHAR(100) NOT NULL,
--    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL,
    password VARCHAR(150) NOT NULL,
    salt VARCHAR(150) NOT NULL
--    cognito_sub TEXT UNIQUE NOT NULL
);

DROP TABLE IF EXISTS user_profiles;
CREATE TABLE user_profiles(
    id UUID PRIMARY KEY REFERENCES users (id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL,
    name VARCHAR(150) NOT NULL,
--    first_name VARCHAR(100) NOT NULL,
--    last_name VARCHAR(50) NOT NULL,
--    email VARCHAR(100) NOT NULL,
--    cognito_sub TEXT UNIQUE NOT NULL
);

DROP TABLE IF EXISTS voice_notes;
CREATE TABLE voice_notes(
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    user_id UUID NOT NULL REFERENCES user_profiles (id),
    uri VARCHAR(150) NOT NULL,
    duration BIGINT NOT NULL,
    recorded_at TIMESTAMPTZ NOT NULL,
    activity_id UUID REFERENCES activities (id)
);
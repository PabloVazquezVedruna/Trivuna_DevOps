-- Insert default roles
INSERT INTO
    roles (rol_name)
VALUES ('USER')
ON DUPLICATE KEY UPDATE
    rol_name = rol_name;

INSERT INTO
    roles (rol_name)
VALUES ('ADMIN')
ON DUPLICATE KEY UPDATE
    rol_name = rol_name;

-- Insert sample courses
INSERT INTO
    courses (course_name, course_score)
VALUES ('DAW1', 0)
ON DUPLICATE KEY UPDATE
    course_name = course_name;

INSERT INTO
    courses (course_name, course_score)
VALUES ('DAW2', 0)
ON DUPLICATE KEY UPDATE
    course_name = course_name;

INSERT INTO
    courses (course_name, course_score)
VALUES ('DAM1', 0)
ON DUPLICATE KEY UPDATE
    course_name = course_name;

INSERT INTO
    courses (course_name, course_score)
VALUES ('DAM2', 0)
ON DUPLICATE KEY UPDATE
    course_name = course_name;

-- Insert sample categories
INSERT INTO
    categories (category_name)
VALUES ('General')
ON DUPLICATE KEY UPDATE
    category_name = category_name;

INSERT INTO
    categories (category_name)
VALUES ('Programación')
ON DUPLICATE KEY UPDATE
    category_name = category_name;

INSERT INTO
    categories (category_name)
VALUES ('Bases de Datos')
ON DUPLICATE KEY UPDATE
    category_name = category_name;

INSERT INTO
    categories (category_name)
VALUES ('Redes')
ON DUPLICATE KEY UPDATE
    category_name = category_name;

-- Insert admin user (password: admin123)
-- BCrypt hash for 'admin123'
INSERT INTO
    users (
        email,
        password,
        username,
        avatar_url,
        name,
        surname1,
        create_date,
        user_score,
        roles_rol_id,
        courses_course_id
    )
SELECT 'admin@trivuna.com', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MNzNRMuNZx1vKYM.ZzYoJqvYRJqQSZy', 'admin', 'https://randomuser.me/api/portraits/lego/1.jpg', 'Admin', 'User', NOW(), 0, r.rol_id, c.course_id
FROM roles r, courses c
WHERE
    r.rol_name = 'ADMIN'
    AND c.course_name = 'DAW1'
    AND NOT EXISTS (
        SELECT 1
        FROM users
        WHERE
            email = 'admin@trivuna.com'
    );
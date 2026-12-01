-- Tylko dla testu P2 (adnotacja @Sql w P2UserProfileRepositoryTest)
-- Tomasz Wójcik (profil 4) zapisany dodatkowo na kurs INTERMEDIATE „Nawigacja morska i śródlądowa” (kurs 3),
-- więc ma dwa zapisy na kursach INTERMEDIATE i bez distinct pojawiłby się w wyniku dwa razy.
insert into user_courses (user_id, course_id, enrollment_date) values
    (4, 3, current_timestamp);

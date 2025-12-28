set search_path to development;

INSERT INTO users (created_on, email, hashed_password, is_active_status, mobile_no, name, role, updated_on) VALUES
(CURRENT_TIMESTAMP, 'vivaan.verma1@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000001', 'Vivaan Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.patel2@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000002', 'Aditya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.iyer3@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000003', 'Arjun Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.gupta4@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000004', 'Reyansh Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.mehta5@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000005', 'Muhammad Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.reddy6@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000006', 'Sai Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.nair7@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000007', 'Arnav Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.kapoor8@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000008', 'Ayaan Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.malhotra9@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000009', 'Krishna Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.chopra10@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000010', 'Ishaan Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.bansal11@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000011', 'Shaurya Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.agarwal12@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000012', 'Atharv Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.jain13@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000013', 'Dhruv Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.khan14@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000014', 'Kabir Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.ali15@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000015', 'Rohan Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.singh16@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000016', 'Vihaan Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.das17@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000017', 'Kunal Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.ghosh18@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000018', 'Ananya Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.mukherjee19@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000019', 'Diya Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.sharma20@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000020', 'Aadhya Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.verma21@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000021', 'Ira Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.patel22@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000022', 'Kavya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.iyer23@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000023', 'Pooja Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.gupta24@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000024', 'Neha Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.mehta25@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000025', 'Sneha Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.reddy26@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000026', 'Ritika Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.nair27@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000027', 'Priya Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.kapoor28@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000028', 'Sanjana Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.malhotra29@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000029', 'Meera Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.chopra30@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000030', 'Aarav Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.bansal31@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000031', 'Vivaan Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.agarwal32@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000032', 'Aditya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.jain33@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000033', 'Arjun Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.khan34@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000034', 'Reyansh Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.ali35@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000035', 'Muhammad Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.singh36@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000036', 'Sai Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.das37@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000037', 'Arnav Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.ghosh38@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000038', 'Ayaan Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.mukherjee39@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000039', 'Krishna Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.sharma40@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000040', 'Ishaan Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.verma41@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000041', 'Shaurya Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.patel42@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000042', 'Atharv Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.iyer43@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000043', 'Dhruv Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.gupta44@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000044', 'Kabir Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.mehta45@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000045', 'Rohan Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.reddy46@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000046', 'Vihaan Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.nair47@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000047', 'Kunal Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.kapoor48@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000048', 'Ananya Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.malhotra49@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000049', 'Diya Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.chopra50@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000050', 'Aadhya Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.bansal51@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000051', 'Ira Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.agarwal52@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000052', 'Kavya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.jain53@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000053', 'Pooja Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.khan54@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000054', 'Neha Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.ali55@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000055', 'Sneha Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.singh56@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000056', 'Ritika Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.das57@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000057', 'Priya Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.ghosh58@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000058', 'Sanjana Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.mukherjee59@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000059', 'Meera Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.sharma60@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000060', 'Aarav Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.verma61@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000061', 'Vivaan Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.patel62@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000062', 'Aditya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.iyer63@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000063', 'Arjun Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.gupta64@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000064', 'Reyansh Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.mehta65@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000065', 'Muhammad Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.reddy66@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000066', 'Sai Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.nair67@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000067', 'Arnav Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.kapoor68@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000068', 'Ayaan Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.malhotra69@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000069', 'Krishna Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.chopra70@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000070', 'Ishaan Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.bansal71@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000071', 'Shaurya Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.agarwal72@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000072', 'Atharv Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.jain73@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000073', 'Dhruv Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.khan74@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000074', 'Kabir Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.ali75@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000075', 'Rohan Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.singh76@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000076', 'Vihaan Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.das77@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000077', 'Kunal Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.ghosh78@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000078', 'Ananya Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.mukherjee79@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000079', 'Diya Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.sharma80@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000080', 'Aadhya Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.verma81@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000081', 'Ira Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.patel82@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000082', 'Kavya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.iyer83@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000083', 'Pooja Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.gupta84@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000084', 'Neha Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.mehta85@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000085', 'Sneha Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.reddy86@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000086', 'Ritika Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.nair87@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000087', 'Priya Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.kapoor88@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000088', 'Sanjana Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.malhotra89@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000089', 'Meera Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.chopra90@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000090', 'Aarav Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.bansal91@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000091', 'Vivaan Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.agarwal92@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000092', 'Aditya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.jain93@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000093', 'Arjun Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.khan94@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000094', 'Reyansh Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.ali95@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000095', 'Muhammad Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.singh96@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000096', 'Sai Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.das97@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000097', 'Arnav Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.ghosh98@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000098', 'Ayaan Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.mukherjee99@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000099', 'Krishna Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.sharma100@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000100', 'Ishaan Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.verma101@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000101', 'Shaurya Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.patel102@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000102', 'Atharv Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.iyer103@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000103', 'Dhruv Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.gupta104@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000104', 'Kabir Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.mehta105@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000105', 'Rohan Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.reddy106@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000106', 'Vihaan Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.nair107@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000107', 'Kunal Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.kapoor108@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000108', 'Ananya Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.malhotra109@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000109', 'Diya Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.chopra110@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000110', 'Aadhya Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.bansal111@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000111', 'Ira Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.agarwal112@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000112', 'Kavya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.jain113@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000113', 'Pooja Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.khan114@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000114', 'Neha Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.ali115@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000115', 'Sneha Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.singh116@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000116', 'Ritika Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.das117@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000117', 'Priya Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.ghosh118@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000118', 'Sanjana Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.mukherjee119@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000119', 'Meera Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.sharma120@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000120', 'Aarav Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.verma121@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000121', 'Vivaan Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.patel122@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000122', 'Aditya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.iyer123@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000123', 'Arjun Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.gupta124@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000124', 'Reyansh Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.mehta125@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000125', 'Muhammad Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.reddy126@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000126', 'Sai Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.nair127@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000127', 'Arnav Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.kapoor128@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000128', 'Ayaan Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.malhotra129@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000129', 'Krishna Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.chopra130@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000130', 'Ishaan Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.bansal131@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000131', 'Shaurya Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.agarwal132@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000132', 'Atharv Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.jain133@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000133', 'Dhruv Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.khan134@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000134', 'Kabir Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.ali135@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000135', 'Rohan Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.singh136@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000136', 'Vihaan Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.das137@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000137', 'Kunal Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.ghosh138@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000138', 'Ananya Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.mukherjee139@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000139', 'Diya Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.sharma140@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000140', 'Aadhya Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.verma141@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000141', 'Ira Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.patel142@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000142', 'Kavya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.iyer143@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000143', 'Pooja Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.gupta144@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000144', 'Neha Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.mehta145@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000145', 'Sneha Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.reddy146@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000146', 'Ritika Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.nair147@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000147', 'Priya Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.kapoor148@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000148', 'Sanjana Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.malhotra149@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000149', 'Meera Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.chopra150@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000150', 'Aarav Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.bansal151@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000151', 'Vivaan Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.agarwal152@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000152', 'Aditya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.jain153@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000153', 'Arjun Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.khan154@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000154', 'Reyansh Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.ali155@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000155', 'Muhammad Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.singh156@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000156', 'Sai Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.das157@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000157', 'Arnav Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.ghosh158@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000158', 'Ayaan Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.mukherjee159@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000159', 'Krishna Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.sharma160@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000160', 'Ishaan Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.verma161@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000161', 'Shaurya Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.patel162@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000162', 'Atharv Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.iyer163@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000163', 'Dhruv Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.gupta164@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000164', 'Kabir Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.mehta165@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000165', 'Rohan Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.reddy166@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000166', 'Vihaan Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.nair167@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000167', 'Kunal Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.kapoor168@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000168', 'Ananya Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.malhotra169@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000169', 'Diya Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.chopra170@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000170', 'Aadhya Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ira.bansal171@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000171', 'Ira Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kavya.agarwal172@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000172', 'Kavya Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'pooja.jain173@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000173', 'Pooja Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'neha.khan174@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000174', 'Neha Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sneha.ali175@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000175', 'Sneha Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ritika.singh176@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000176', 'Ritika Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'priya.das177@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000177', 'Priya Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sanjana.ghosh178@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000178', 'Sanjana Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'meera.mukherjee179@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000179', 'Meera Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aarav.sharma180@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000180', 'Aarav Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vivaan.verma181@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000181', 'Vivaan Verma', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aditya.patel182@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000182', 'Aditya Patel', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arjun.iyer183@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000183', 'Arjun Iyer', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'reyansh.gupta184@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000184', 'Reyansh Gupta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'muhammad.mehta185@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000185', 'Muhammad Mehta', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'sai.reddy186@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000186', 'Sai Reddy', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'arnav.nair187@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000187', 'Arnav Nair', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ayaan.kapoor188@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000188', 'Ayaan Kapoor', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'krishna.malhotra189@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000189', 'Krishna Malhotra', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ishaan.chopra190@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000190', 'Ishaan Chopra', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'shaurya.bansal191@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000191', 'Shaurya Bansal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'atharv.agarwal192@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000192', 'Atharv Agarwal', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'dhruv.jain193@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000193', 'Dhruv Jain', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kabir.khan194@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000194', 'Kabir Khan', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'rohan.ali195@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000195', 'Rohan Ali', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'vihaan.singh196@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000196', 'Vihaan Singh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'kunal.das197@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000197', 'Kunal Das', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'ananya.ghosh198@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'INACTIVE', '9800000198', 'Ananya Ghosh', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'diya.mukherjee199@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000199', 'Diya Mukherjee', 'USER', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'aadhya.sharma200@example.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '9800000200', 'Aadhya Sharma', 'ADMIN', CURRENT_TIMESTAMP),
(CURRENT_TIMESTAMP, 'samayj04@gmail.com', '$argon2id$v=19$m=16384,t=3,p=1$72ItWR+8uLNiFZY/GySpDA$n2j7sQXhOjL2f+xlc5XJn/5/lgL3xn9alNMT9BAms4I', 'ACTIVE', '7776688990', 'Samay Jain', 'ADMIN', CURRENT_TIMESTAMP);





INSERT INTO address (created_on, created_by, updated_on, updated_by, address, city, land_mark, mobile_no, pincode, state, user_id) VALUES

-- USER 1
(CURRENT_TIMESTAMP,1,CURRENT_TIMESTAMP,1,'House No 12, MG Road','Bengaluru','Near Metro Station','9800000001',56001,'Karnataka',1),
(CURRENT_TIMESTAMP,1,CURRENT_TIMESTAMP,1,'Plot No 45, Brigade Road','Bengaluru','Near City Park','9800000001',56002,'Karnataka',1),
(CURRENT_TIMESTAMP,1,CURRENT_TIMESTAMP,1,'Villa 7, Lake View Road','Bengaluru','Next to Hospital','9800000001',56003,'Karnataka',1),

-- USER 2
(CURRENT_TIMESTAMP,2,CURRENT_TIMESTAMP,2,'No 88, Park Street','Mumbai','Opposite City Mall','9800000002',40001,'Maharashtra',2),
(CURRENT_TIMESTAMP,2,CURRENT_TIMESTAMP,2,'House No 19, Link Road','Mumbai','Near Bus Stand','9800000002',40002,'Maharashtra',2),
(CURRENT_TIMESTAMP,2,CURRENT_TIMESTAMP,2,'Apartment 302, Ring Road','Mumbai','Close to Railway Station','9800000002',40003,'Maharashtra',2),

-- USER 3
(CURRENT_TIMESTAMP,3,CURRENT_TIMESTAMP,3,'Plot No 14, Station Road','Delhi','Near Government School','9800000003',11001,'Delhi',3),
(CURRENT_TIMESTAMP,3,CURRENT_TIMESTAMP,3,'House No 56, Gandhi Nagar','Delhi','Near Temple','9800000003',11002,'Delhi',3),
(CURRENT_TIMESTAMP,3,CURRENT_TIMESTAMP,3,'Villa 3, Nehru Street','Delhi','Near City Park','9800000003',11003,'Delhi',3),

-- USER 4
(CURRENT_TIMESTAMP,4,CURRENT_TIMESTAMP,4,'No 71, Lake View Road','Hyderabad','Near Metro Station','9800000004',50001,'Telangana',4),
(CURRENT_TIMESTAMP,4,CURRENT_TIMESTAMP,4,'House No 22, Market Road','Hyderabad','Opposite City Mall','9800000004',50002,'Telangana',4),
(CURRENT_TIMESTAMP,4,CURRENT_TIMESTAMP,4,'Plot No 9, Sector Road','Hyderabad','Behind Police Station','9800000004',50003,'Telangana',4),

-- USER 5
(CURRENT_TIMESTAMP,5,CURRENT_TIMESTAMP,5,'Villa 18, Temple Street','Chennai','Near Temple','9800000005',60001,'Tamil Nadu',5),
(CURRENT_TIMESTAMP,5,CURRENT_TIMESTAMP,5,'House No 64, MG Road','Chennai','Next to Hospital','9800000005',60002,'Tamil Nadu',5),
(CURRENT_TIMESTAMP,5,CURRENT_TIMESTAMP,5,'No 102, Brigade Road','Chennai','Near Bus Stand','9800000005',60003,'Tamil Nadu',5),

-- USER 6
(CURRENT_TIMESTAMP,6,CURRENT_TIMESTAMP,6,'Plot No 27, Park Street','Pune','Near City Park','9800000006',41101,'Maharashtra',6),
(CURRENT_TIMESTAMP,6,CURRENT_TIMESTAMP,6,'House No 33, Link Road','Pune','Close to Railway Station','9800000006',41102,'Maharashtra',6),
(CURRENT_TIMESTAMP,6,CURRENT_TIMESTAMP,6,'Apartment 201, Ring Road','Pune','Near Metro Station','9800000006',41103,'Maharashtra',6),

-- USER 7
(CURRENT_TIMESTAMP,7,CURRENT_TIMESTAMP,7,'House No 9, Station Road','Kolkata','Near Government School','9800000007',70001,'West Bengal',7),
(CURRENT_TIMESTAMP,7,CURRENT_TIMESTAMP,7,'Villa 4, Gandhi Nagar','Kolkata','Near Temple','9800000007',70002,'West Bengal',7),
(CURRENT_TIMESTAMP,7,CURRENT_TIMESTAMP,7,'No 56, Nehru Street','Kolkata','Opposite City Mall','9800000007',70003,'West Bengal',7),

-- USER 8
(CURRENT_TIMESTAMP,8,CURRENT_TIMESTAMP,8,'Plot No 38, Lake View Road','Ahmedabad','Near City Park','9800000008',38001,'Gujarat',8),
(CURRENT_TIMESTAMP,8,CURRENT_TIMESTAMP,8,'House No 81, Market Road','Ahmedabad','Near Bus Stand','9800000008',38002,'Gujarat',8),
(CURRENT_TIMESTAMP,8,CURRENT_TIMESTAMP,8,'Villa 11, Sector Road','Ahmedabad','Next to Hospital','9800000008',38003,'Gujarat',8),

-- USER 9
(CURRENT_TIMESTAMP,9,CURRENT_TIMESTAMP,9,'No 90, Temple Street','Jaipur','Near Temple','9800000009',30201,'Rajasthan',9),
(CURRENT_TIMESTAMP,9,CURRENT_TIMESTAMP,9,'House No 47, MG Road','Jaipur','Near Metro Station','9800000009',30202,'Rajasthan',9),
(CURRENT_TIMESTAMP,9,CURRENT_TIMESTAMP,9,'Plot No 16, Brigade Road','Jaipur','Near City Park','9800000009',30203,'Rajasthan',9),

-- USER 10
(CURRENT_TIMESTAMP,10,CURRENT_TIMESTAMP,10,'Villa 21, Park Street','Kochi','Close to Railway Station','9800000010',68201,'Kerala',10),
(CURRENT_TIMESTAMP,10,CURRENT_TIMESTAMP,10,'House No 73, Link Road','Kochi','Near Bus Stand','9800000010',68202,'Kerala',10),
(CURRENT_TIMESTAMP,10,CURRENT_TIMESTAMP,10,'No 39, Ring Road','Kochi','Near Metro Station','9800000010',68203,'Kerala',10),

-- USER 11
(CURRENT_TIMESTAMP,11,CURRENT_TIMESTAMP,11,'House No 41, MG Road','Indore','Near City Park','9800000011',45201,'Madhya Pradesh',11),
(CURRENT_TIMESTAMP,11,CURRENT_TIMESTAMP,11,'Plot No 18, Market Road','Indore','Near Bus Stand','9800000011',45202,'Madhya Pradesh',11),
(CURRENT_TIMESTAMP,11,CURRENT_TIMESTAMP,11,'Villa 6, Ring Road','Indore','Next to Hospital','9800000011',45203,'Madhya Pradesh',11),

-- USER 12
(CURRENT_TIMESTAMP,12,CURRENT_TIMESTAMP,12,'No 72, Brigade Road','Coimbatore','Near Metro Station','9800000012',64101,'Tamil Nadu',12),
(CURRENT_TIMESTAMP,12,CURRENT_TIMESTAMP,12,'House No 29, Lake View Road','Coimbatore','Near Temple','9800000012',64102,'Tamil Nadu',12),
(CURRENT_TIMESTAMP,12,CURRENT_TIMESTAMP,12,'Apartment 204, Sector Road','Coimbatore','Opposite City Mall','9800000012',64103,'Tamil Nadu',12),

-- USER 13
(CURRENT_TIMESTAMP,13,CURRENT_TIMESTAMP,13,'Plot No 11, Station Road','Bengaluru','Near Government School','9800000013',56011,'Karnataka',13),
(CURRENT_TIMESTAMP,13,CURRENT_TIMESTAMP,13,'House No 66, Gandhi Nagar','Bengaluru','Near City Park','9800000013',56012,'Karnataka',13),
(CURRENT_TIMESTAMP,13,CURRENT_TIMESTAMP,13,'Villa 14, Temple Street','Bengaluru','Near Temple','9800000013',56013,'Karnataka',13),

-- USER 14
(CURRENT_TIMESTAMP,14,CURRENT_TIMESTAMP,14,'No 58, Park Street','Mumbai','Opposite City Mall','9800000014',40011,'Maharashtra',14),
(CURRENT_TIMESTAMP,14,CURRENT_TIMESTAMP,14,'House No 23, Link Road','Mumbai','Near Bus Stand','9800000014',40012,'Maharashtra',14),
(CURRENT_TIMESTAMP,14,CURRENT_TIMESTAMP,14,'Apartment 310, Ring Road','Mumbai','Close to Railway Station','9800000014',40013,'Maharashtra',14),

-- USER 15
(CURRENT_TIMESTAMP,15,CURRENT_TIMESTAMP,15,'Villa 9, Nehru Street','Delhi','Near Metro Station','9800000015',11011,'Delhi',15),
(CURRENT_TIMESTAMP,15,CURRENT_TIMESTAMP,15,'House No 74, Market Road','Delhi','Next to Hospital','9800000015',11012,'Delhi',15),
(CURRENT_TIMESTAMP,15,CURRENT_TIMESTAMP,15,'Plot No 32, Sector Road','Delhi','Near City Park','9800000015',11013,'Delhi',15),

-- USER 16
(CURRENT_TIMESTAMP,16,CURRENT_TIMESTAMP,16,'House No 18, MG Road','Hyderabad','Near Metro Station','9800000016',50011,'Telangana',16),
(CURRENT_TIMESTAMP,16,CURRENT_TIMESTAMP,16,'Plot No 41, Brigade Road','Hyderabad','Near Temple','9800000016',50012,'Telangana',16),
(CURRENT_TIMESTAMP,16,CURRENT_TIMESTAMP,16,'Villa 22, Lake View Road','Hyderabad','Next to Hospital','9800000016',50013,'Telangana',16),

-- USER 17
(CURRENT_TIMESTAMP,17,CURRENT_TIMESTAMP,17,'No 67, Market Road','Chennai','Near Bus Stand','9800000017',60011,'Tamil Nadu',17),
(CURRENT_TIMESTAMP,17,CURRENT_TIMESTAMP,17,'House No 35, Ring Road','Chennai','Near City Park','9800000017',60012,'Tamil Nadu',17),
(CURRENT_TIMESTAMP,17,CURRENT_TIMESTAMP,17,'Apartment 105, Sector Road','Chennai','Near Metro Station','9800000017',60013,'Tamil Nadu',17),

-- USER 18
(CURRENT_TIMESTAMP,18,CURRENT_TIMESTAMP,18,'Plot No 26, Park Street','Pune','Close to Railway Station','9800000018',41111,'Maharashtra',18),
(CURRENT_TIMESTAMP,18,CURRENT_TIMESTAMP,18,'House No 59, Link Road','Pune','Near Bus Stand','9800000018',41112,'Maharashtra',18),
(CURRENT_TIMESTAMP,18,CURRENT_TIMESTAMP,18,'Villa 3, Temple Street','Pune','Near Temple','9800000018',41113,'Maharashtra',18),

-- USER 19
(CURRENT_TIMESTAMP,19,CURRENT_TIMESTAMP,19,'House No 8, Station Road','Kolkata','Near Government School','9800000019',70011,'West Bengal',19),
(CURRENT_TIMESTAMP,19,CURRENT_TIMESTAMP,19,'Villa 17, Gandhi Nagar','Kolkata','Near City Park','9800000019',70012,'West Bengal',19),
(CURRENT_TIMESTAMP,19,CURRENT_TIMESTAMP,19,'No 92, Nehru Street','Kolkata','Opposite City Mall','9800000019',70013,'West Bengal',19),

-- USER 20
(CURRENT_TIMESTAMP,20,CURRENT_TIMESTAMP,20,'Plot No 44, Lake View Road','Ahmedabad','Near City Park','9800000020',38011,'Gujarat',20),
(CURRENT_TIMESTAMP,20,CURRENT_TIMESTAMP,20,'House No 61, Market Road','Ahmedabad','Near Bus Stand','9800000020',38012,'Gujarat',20),
(CURRENT_TIMESTAMP,20,CURRENT_TIMESTAMP,20,'Villa 19, Sector Road','Ahmedabad','Next to Hospital','9800000020',38013,'Gujarat',20),

-- USER 21
(CURRENT_TIMESTAMP,21,CURRENT_TIMESTAMP,21,'House No 14, MG Road','Jaipur','Near Metro Station','9800000021',30211,'Rajasthan',21),
(CURRENT_TIMESTAMP,21,CURRENT_TIMESTAMP,21,'Plot No 37, Brigade Road','Jaipur','Near City Park','9800000021',30212,'Rajasthan',21),
(CURRENT_TIMESTAMP,21,CURRENT_TIMESTAMP,21,'Villa 6, Lake View Road','Jaipur','Near Temple','9800000021',30213,'Rajasthan',21),

-- USER 22
(CURRENT_TIMESTAMP,22,CURRENT_TIMESTAMP,22,'No 83, Park Street','Kochi','Close to Railway Station','9800000022',68211,'Kerala',22),
(CURRENT_TIMESTAMP,22,CURRENT_TIMESTAMP,22,'House No 25, Link Road','Kochi','Near Bus Stand','9800000022',68212,'Kerala',22),
(CURRENT_TIMESTAMP,22,CURRENT_TIMESTAMP,22,'Apartment 210, Ring Road','Kochi','Near Metro Station','9800000022',68213,'Kerala',22),

-- USER 23
(CURRENT_TIMESTAMP,23,CURRENT_TIMESTAMP,23,'Plot No 19, Station Road','Indore','Near Government School','9800000023',45211,'Madhya Pradesh',23),
(CURRENT_TIMESTAMP,23,CURRENT_TIMESTAMP,23,'House No 68, Gandhi Nagar','Indore','Near City Park','9800000023',45212,'Madhya Pradesh',23),
(CURRENT_TIMESTAMP,23,CURRENT_TIMESTAMP,23,'Villa 15, Temple Street','Indore','Near Temple','9800000023',45213,'Madhya Pradesh',23),

-- USER 24
(CURRENT_TIMESTAMP,24,CURRENT_TIMESTAMP,24,'No 57, Park Street','Coimbatore','Opposite City Mall','9800000024',64111,'Tamil Nadu',24),
(CURRENT_TIMESTAMP,24,CURRENT_TIMESTAMP,24,'House No 34, Lake View Road','Coimbatore','Near Temple','9800000024',64112,'Tamil Nadu',24),
(CURRENT_TIMESTAMP,24,CURRENT_TIMESTAMP,24,'Apartment 305, Sector Road','Coimbatore','Near Metro Station','9800000024',64113,'Tamil Nadu',24),

-- USER 25
(CURRENT_TIMESTAMP,25,CURRENT_TIMESTAMP,25,'Villa 11, Nehru Street','Bengaluru','Near Metro Station','9800000025',56021,'Karnataka',25),
(CURRENT_TIMESTAMP,25,CURRENT_TIMESTAMP,25,'House No 76, Market Road','Bengaluru','Next to Hospital','9800000025',56022,'Karnataka',25),
(CURRENT_TIMESTAMP,25,CURRENT_TIMESTAMP,25,'Plot No 29, Sector Road','Bengaluru','Near City Park','9800000025',56023,'Karnataka',25),

-- USER 26
(CURRENT_TIMESTAMP,26,CURRENT_TIMESTAMP,26,'House No 21, MG Road','Mumbai','Near Bus Stand','9800000026',40021,'Maharashtra',26),
(CURRENT_TIMESTAMP,26,CURRENT_TIMESTAMP,26,'Plot No 48, Brigade Road','Mumbai','Opposite City Mall','9800000026',40022,'Maharashtra',26),
(CURRENT_TIMESTAMP,26,CURRENT_TIMESTAMP,26,'Apartment 412, Ring Road','Mumbai','Close to Railway Station','9800000026',40023,'Maharashtra',26),

-- USER 27
(CURRENT_TIMESTAMP,27,CURRENT_TIMESTAMP,27,'No 69, Temple Street','Delhi','Near Temple','9800000027',11021,'Delhi',27),
(CURRENT_TIMESTAMP,27,CURRENT_TIMESTAMP,27,'House No 52, MG Road','Delhi','Near Metro Station','9800000027',11022,'Delhi',27),
(CURRENT_TIMESTAMP,27,CURRENT_TIMESTAMP,27,'Villa 8, Lake View Road','Delhi','Near City Park','9800000027',11023,'Delhi',27),

-- USER 28
(CURRENT_TIMESTAMP,28,CURRENT_TIMESTAMP,28,'Plot No 35, Park Street','Hyderabad','Near Government School','9800000028',50021,'Telangana',28),
(CURRENT_TIMESTAMP,28,CURRENT_TIMESTAMP,28,'House No 63, Link Road','Hyderabad','Near Bus Stand','9800000028',50022,'Telangana',28),
(CURRENT_TIMESTAMP,28,CURRENT_TIMESTAMP,28,'Villa 19, Temple Street','Hyderabad','Near Temple','9800000028',50023,'Telangana',28),

-- USER 29
(CURRENT_TIMESTAMP,29,CURRENT_TIMESTAMP,29,'House No 16, Station Road','Chennai','Near Government School','9800000029',60021,'Tamil Nadu',29),
(CURRENT_TIMESTAMP,29,CURRENT_TIMESTAMP,29,'Villa 5, Gandhi Nagar','Chennai','Near City Park','9800000029',60022,'Tamil Nadu',29),
(CURRENT_TIMESTAMP,29,CURRENT_TIMESTAMP,29,'No 94, Nehru Street','Chennai','Opposite City Mall','9800000029',60023,'Tamil Nadu',29),

-- USER 30
(CURRENT_TIMESTAMP,30,CURRENT_TIMESTAMP,30,'Plot No 42, Lake View Road','Pune','Near City Park','9800000030',41121,'Maharashtra',30),
(CURRENT_TIMESTAMP,30,CURRENT_TIMESTAMP,30,'House No 71, Market Road','Pune','Near Bus Stand','9800000030',41122,'Maharashtra',30),
(CURRENT_TIMESTAMP,30,CURRENT_TIMESTAMP,30,'Villa 23, Sector Road','Pune','Next to Hospital','9800000030',41123,'Maharashtra',30),

-- USER 31
(CURRENT_TIMESTAMP,31,CURRENT_TIMESTAMP,31,'House No 28, MG Road','Kolkata','Near Metro Station','9800000031',70021,'West Bengal',31),
(CURRENT_TIMESTAMP,31,CURRENT_TIMESTAMP,31,'Plot No 54, Brigade Road','Kolkata','Near City Park','9800000031',70022,'West Bengal',31),
(CURRENT_TIMESTAMP,31,CURRENT_TIMESTAMP,31,'Villa 9, Lake View Road','Kolkata','Near Temple','9800000031',70023,'West Bengal',31),

-- USER 32
(CURRENT_TIMESTAMP,32,CURRENT_TIMESTAMP,32,'No 61, Park Street','Ahmedabad','Opposite City Mall','9800000032',38021,'Gujarat',32),
(CURRENT_TIMESTAMP,32,CURRENT_TIMESTAMP,32,'House No 17, Market Road','Ahmedabad','Near Bus Stand','9800000032',38022,'Gujarat',32),
(CURRENT_TIMESTAMP,32,CURRENT_TIMESTAMP,32,'Apartment 208, Ring Road','Ahmedabad','Next to Hospital','9800000032',38023,'Gujarat',32),

-- USER 33
(CURRENT_TIMESTAMP,33,CURRENT_TIMESTAMP,33,'Plot No 23, Station Road','Jaipur','Near Government School','9800000033',30221,'Rajasthan',33),
(CURRENT_TIMESTAMP,33,CURRENT_TIMESTAMP,33,'House No 69, Gandhi Nagar','Jaipur','Near City Park','9800000033',30222,'Rajasthan',33),
(CURRENT_TIMESTAMP,33,CURRENT_TIMESTAMP,33,'Villa 12, Temple Street','Jaipur','Near Temple','9800000033',30223,'Rajasthan',33),

-- USER 34
(CURRENT_TIMESTAMP,34,CURRENT_TIMESTAMP,34,'No 48, Park Street','Kochi','Close to Railway Station','9800000034',68221,'Kerala',34),
(CURRENT_TIMESTAMP,34,CURRENT_TIMESTAMP,34,'House No 36, Link Road','Kochi','Near Bus Stand','9800000034',68222,'Kerala',34),
(CURRENT_TIMESTAMP,34,CURRENT_TIMESTAMP,34,'Apartment 315, Ring Road','Kochi','Near Metro Station','9800000034',68223,'Kerala',34),

-- USER 35
(CURRENT_TIMESTAMP,35,CURRENT_TIMESTAMP,35,'Plot No 31, Station Road','Indore','Near Government School','9800000035',45221,'Madhya Pradesh',35),
(CURRENT_TIMESTAMP,35,CURRENT_TIMESTAMP,35,'House No 58, Gandhi Nagar','Indore','Near City Park','9800000035',45222,'Madhya Pradesh',35),
(CURRENT_TIMESTAMP,35,CURRENT_TIMESTAMP,35,'Villa 17, Temple Street','Indore','Near Temple','9800000035',45223,'Madhya Pradesh',35),

-- USER 36
(CURRENT_TIMESTAMP,36,CURRENT_TIMESTAMP,36,'No 73, Park Street','Coimbatore','Opposite City Mall','9800000036',64121,'Tamil Nadu',36),
(CURRENT_TIMESTAMP,36,CURRENT_TIMESTAMP,36,'House No 41, Lake View Road','Coimbatore','Near Temple','9800000036',64122,'Tamil Nadu',36),
(CURRENT_TIMESTAMP,36,CURRENT_TIMESTAMP,36,'Apartment 402, Sector Road','Coimbatore','Near Metro Station','9800000036',64123,'Tamil Nadu',36),

-- USER 37
(CURRENT_TIMESTAMP,37,CURRENT_TIMESTAMP,37,'Villa 10, Nehru Street','Bengaluru','Near Metro Station','9800000037',56031,'Karnataka',37),
(CURRENT_TIMESTAMP,37,CURRENT_TIMESTAMP,37,'House No 84, Market Road','Bengaluru','Next to Hospital','9800000037',56032,'Karnataka',37),
(CURRENT_TIMESTAMP,37,CURRENT_TIMESTAMP,37,'Plot No 26, Sector Road','Bengaluru','Near City Park','9800000037',56033,'Karnataka',37),

-- USER 38
(CURRENT_TIMESTAMP,38,CURRENT_TIMESTAMP,38,'House No 24, MG Road','Mumbai','Near Bus Stand','9800000038',40031,'Maharashtra',38),
(CURRENT_TIMESTAMP,38,CURRENT_TIMESTAMP,38,'Plot No 52, Brigade Road','Mumbai','Opposite City Mall','9800000038',40032,'Maharashtra',38),
(CURRENT_TIMESTAMP,38,CURRENT_TIMESTAMP,38,'Apartment 510, Ring Road','Mumbai','Close to Railway Station','9800000038',40033,'Maharashtra',38),

-- USER 39
(CURRENT_TIMESTAMP,39,CURRENT_TIMESTAMP,39,'No 77, Temple Street','Delhi','Near Temple','9800000039',11031,'Delhi',39),
(CURRENT_TIMESTAMP,39,CURRENT_TIMESTAMP,39,'House No 63, MG Road','Delhi','Near Metro Station','9800000039',11032,'Delhi',39),
(CURRENT_TIMESTAMP,39,CURRENT_TIMESTAMP,39,'Villa 16, Lake View Road','Delhi','Near City Park','9800000039',11033,'Delhi',39),

-- USER 40
(CURRENT_TIMESTAMP,40,CURRENT_TIMESTAMP,40,'Plot No 39, Park Street','Hyderabad','Near Government School','9800000040',50031,'Telangana',40),
(CURRENT_TIMESTAMP,40,CURRENT_TIMESTAMP,40,'House No 72, Link Road','Hyderabad','Near Bus Stand','9800000040',50032,'Telangana',40),
(CURRENT_TIMESTAMP,40,CURRENT_TIMESTAMP,40,'Villa 25, Temple Street','Hyderabad','Near Temple','9800000040',50033,'Telangana',40),

-- USER 41
(CURRENT_TIMESTAMP,41,CURRENT_TIMESTAMP,41,'House No 19, Station Road','Chennai','Near Government School','9800000041',60031,'Tamil Nadu',41),
(CURRENT_TIMESTAMP,41,CURRENT_TIMESTAMP,41,'Villa 8, Gandhi Nagar','Chennai','Near City Park','9800000041',60032,'Tamil Nadu',41),
(CURRENT_TIMESTAMP,41,CURRENT_TIMESTAMP,41,'No 103, Nehru Street','Chennai','Opposite City Mall','9800000041',60033,'Tamil Nadu',41),

-- USER 42
(CURRENT_TIMESTAMP,42,CURRENT_TIMESTAMP,42,'Plot No 47, Lake View Road','Pune','Near City Park','9800000042',41131,'Maharashtra',42),
(CURRENT_TIMESTAMP,42,CURRENT_TIMESTAMP,42,'House No 66, Market Road','Pune','Near Bus Stand','9800000042',41132,'Maharashtra',42),
(CURRENT_TIMESTAMP,42,CURRENT_TIMESTAMP,42,'Villa 29, Sector Road','Pune','Next to Hospital','9800000042',41133,'Maharashtra',42),

-- USER 43
(CURRENT_TIMESTAMP,43,CURRENT_TIMESTAMP,43,'House No 32, MG Road','Jaipur','Near Metro Station','9800000043',30231,'Rajasthan',43),
(CURRENT_TIMESTAMP,43,CURRENT_TIMESTAMP,43,'Plot No 59, Brigade Road','Jaipur','Near City Park','9800000043',30232,'Rajasthan',43),
(CURRENT_TIMESTAMP,43,CURRENT_TIMESTAMP,43,'Villa 13, Lake View Road','Jaipur','Near Temple','9800000043',30233,'Rajasthan',43),

-- USER 44
(CURRENT_TIMESTAMP,44,CURRENT_TIMESTAMP,44,'No 68, Park Street','Kochi','Close to Railway Station','9800000044',68231,'Kerala',44),
(CURRENT_TIMESTAMP,44,CURRENT_TIMESTAMP,44,'House No 44, Link Road','Kochi','Near Bus Stand','9800000044',68232,'Kerala',44),
(CURRENT_TIMESTAMP,44,CURRENT_TIMESTAMP,44,'Apartment 318, Ring Road','Kochi','Near Metro Station','9800000044',68233,'Kerala',44),

-- USER 45
(CURRENT_TIMESTAMP,45,CURRENT_TIMESTAMP,45,'Plot No 27, Station Road','Indore','Near Government School','9800000045',45231,'Madhya Pradesh',45),
(CURRENT_TIMESTAMP,45,CURRENT_TIMESTAMP,45,'House No 62, Gandhi Nagar','Indore','Near City Park','9800000045',45232,'Madhya Pradesh',45),
(CURRENT_TIMESTAMP,45,CURRENT_TIMESTAMP,45,'Villa 21, Temple Street','Indore','Near Temple','9800000045',45233,'Madhya Pradesh',45),

-- USER 46
(CURRENT_TIMESTAMP,46,CURRENT_TIMESTAMP,46,'No 79, Park Street','Coimbatore','Opposite City Mall','9800000046',64131,'Tamil Nadu',46),
(CURRENT_TIMESTAMP,46,CURRENT_TIMESTAMP,46,'House No 49, Lake View Road','Coimbatore','Near Temple','9800000046',64132,'Tamil Nadu',46),
(CURRENT_TIMESTAMP,46,CURRENT_TIMESTAMP,46,'Apartment 406, Sector Road','Coimbatore','Near Metro Station','9800000046',64133,'Tamil Nadu',46),

-- USER 47
(CURRENT_TIMESTAMP,47,CURRENT_TIMESTAMP,47,'Villa 14, Nehru Street','Bengaluru','Near Metro Station','9800000047',56041,'Karnataka',47),
(CURRENT_TIMESTAMP,47,CURRENT_TIMESTAMP,47,'House No 91, Market Road','Bengaluru','Next to Hospital','9800000047',56042,'Karnataka',47),
(CURRENT_TIMESTAMP,47,CURRENT_TIMESTAMP,47,'Plot No 33, Sector Road','Bengaluru','Near City Park','9800000047',56043,'Karnataka',47),

-- USER 48
(CURRENT_TIMESTAMP,48,CURRENT_TIMESTAMP,48,'House No 29, MG Road','Mumbai','Near Bus Stand','9800000048',40041,'Maharashtra',48),
(CURRENT_TIMESTAMP,48,CURRENT_TIMESTAMP,48,'Plot No 57, Brigade Road','Mumbai','Opposite City Mall','9800000048',40042,'Maharashtra',48),
(CURRENT_TIMESTAMP,48,CURRENT_TIMESTAMP,48,'Apartment 612, Ring Road','Mumbai','Close to Railway Station','9800000048',40043,'Maharashtra',48),

-- USER 49
(CURRENT_TIMESTAMP,49,CURRENT_TIMESTAMP,49,'No 84, Temple Street','Delhi','Near Temple','9800000049',11041,'Delhi',49),
(CURRENT_TIMESTAMP,49,CURRENT_TIMESTAMP,49,'House No 71, MG Road','Delhi','Near Metro Station','9800000049',11042,'Delhi',49),
(CURRENT_TIMESTAMP,49,CURRENT_TIMESTAMP,49,'Villa 19, Lake View Road','Delhi','Near City Park','9800000049',11043,'Delhi',49),

-- USER 50
(CURRENT_TIMESTAMP,50,CURRENT_TIMESTAMP,50,'Plot No 46, Park Street','Hyderabad','Near Government School','9800000050',50041,'Telangana',50),
(CURRENT_TIMESTAMP,50,CURRENT_TIMESTAMP,50,'House No 79, Link Road','Hyderabad','Near Bus Stand','9800000050',50042,'Telangana',50),
(CURRENT_TIMESTAMP,50,CURRENT_TIMESTAMP,50,'Villa 31, Temple Street','Hyderabad','Near Temple','9800000050',50043,'Telangana',50),

-- USER 51
(CURRENT_TIMESTAMP,51,CURRENT_TIMESTAMP,51,'House No 34, MG Road','Chandigarh','Near Metro Station','9800000051',16011,'Chandigarh',51),
(CURRENT_TIMESTAMP,51,CURRENT_TIMESTAMP,51,'Plot No 22, Sector 15','Chandigarh','Near City Park','9800000051',16012,'Chandigarh',51),
(CURRENT_TIMESTAMP,51,CURRENT_TIMESTAMP,51,'Villa 4, Lake View Road','Chandigarh','Near Sukhna Lake','9800000051',16013,'Chandigarh',51),

-- USER 52
(CURRENT_TIMESTAMP,52,CURRENT_TIMESTAMP,52,'No 67, Park Street','Amritsar','Close to Railway Station','9800000052',14311,'Punjab',52),
(CURRENT_TIMESTAMP,52,CURRENT_TIMESTAMP,52,'House No 18, Hall Road','Amritsar','Near Bus Stand','9800000052',14312,'Punjab',52),
(CURRENT_TIMESTAMP,52,CURRENT_TIMESTAMP,52,'Plot No 41, GT Road','Amritsar','Near Golden Temple','9800000052',14313,'Punjab',52),

-- USER 53
(CURRENT_TIMESTAMP,53,CURRENT_TIMESTAMP,53,'House No 26, Civil Lines','Ludhiana','Near Government College','9800000053',14111,'Punjab',53),
(CURRENT_TIMESTAMP,53,CURRENT_TIMESTAMP,53,'Plot No 58, Industrial Area','Ludhiana','Near Factory Area','9800000053',14112,'Punjab',53),
(CURRENT_TIMESTAMP,53,CURRENT_TIMESTAMP,53,'Villa 12, Model Town','Ludhiana','Near City Park','9800000053',14113,'Punjab',53),

-- USER 54
(CURRENT_TIMESTAMP,54,CURRENT_TIMESTAMP,54,'No 49, Mall Road','Shimla','Near Ridge Ground','9800000054',17111,'Himachal Pradesh',54),
(CURRENT_TIMESTAMP,54,CURRENT_TIMESTAMP,54,'House No 7, Jakhoo Road','Shimla','Near Hanuman Temple','9800000054',17112,'Himachal Pradesh',54),
(CURRENT_TIMESTAMP,54,CURRENT_TIMESTAMP,54,'Cottage 3, Kufri Road','Shimla','Near Kufri','9800000054',17113,'Himachal Pradesh',54),

-- USER 55
(CURRENT_TIMESTAMP,55,CURRENT_TIMESTAMP,55,'House No 62, Station Road','Udaipur','Near City Palace','9800000055',31311,'Rajasthan',55),
(CURRENT_TIMESTAMP,55,CURRENT_TIMESTAMP,55,'Plot No 29, Lake Pichola Road','Udaipur','Near Lake View','9800000055',31312,'Rajasthan',55),
(CURRENT_TIMESTAMP,55,CURRENT_TIMESTAMP,55,'Villa 8, Hiran Magri','Udaipur','Near Market','9800000055',31313,'Rajasthan',55),

-- USER 56
(CURRENT_TIMESTAMP,56,CURRENT_TIMESTAMP,56,'House No 15, Ring Road','Surat','Near Textile Market','9800000056',39511,'Gujarat',56),
(CURRENT_TIMESTAMP,56,CURRENT_TIMESTAMP,56,'Plot No 44, Varachha Road','Surat','Near Diamond Bourse','9800000056',39512,'Gujarat',56),
(CURRENT_TIMESTAMP,56,CURRENT_TIMESTAMP,56,'Villa 19, Adajan','Surat','Near Riverfront','9800000056',39513,'Gujarat',56),

-- USER 57
(CURRENT_TIMESTAMP,57,CURRENT_TIMESTAMP,57,'No 81, Law Garden Road','Ahmedabad','Near Law Garden','9800000057',38051,'Gujarat',57),
(CURRENT_TIMESTAMP,57,CURRENT_TIMESTAMP,57,'House No 38, CG Road','Ahmedabad','Near Metro Station','9800000057',38052,'Gujarat',57),
(CURRENT_TIMESTAMP,57,CURRENT_TIMESTAMP,57,'Plot No 27, Bopal Road','Ahmedabad','Near School','9800000057',38053,'Gujarat',57),

-- USER 58
(CURRENT_TIMESTAMP,58,CURRENT_TIMESTAMP,58,'House No 19, FC Road','Pune','Near Fergusson College','9800000058',41151,'Maharashtra',58),
(CURRENT_TIMESTAMP,58,CURRENT_TIMESTAMP,58,'Plot No 63, Hinjewadi','Pune','Near IT Park','9800000058',41152,'Maharashtra',58),
(CURRENT_TIMESTAMP,58,CURRENT_TIMESTAMP,58,'Villa 21, Baner Road','Pune','Near Highway','9800000058',41153,'Maharashtra',58),

-- USER 59
(CURRENT_TIMESTAMP,59,CURRENT_TIMESTAMP,59,'No 54, MG Road','Nagpur','Near Metro Station','9800000059',44011,'Maharashtra',59),
(CURRENT_TIMESTAMP,59,CURRENT_TIMESTAMP,59,'House No 28, Wardha Road','Nagpur','Near Bus Stand','9800000059',44012,'Maharashtra',59),
(CURRENT_TIMESTAMP,59,CURRENT_TIMESTAMP,59,'Plot No 17, Trimurti Nagar','Nagpur','Near School','9800000059',44013,'Maharashtra',59),

-- USER 60
(CURRENT_TIMESTAMP,60,CURRENT_TIMESTAMP,60,'House No 9, Boring Road','Patna','Near Coaching Hub','9800000060',80011,'Bihar',60),
(CURRENT_TIMESTAMP,60,CURRENT_TIMESTAMP,60,'Plot No 52, Bailey Road','Patna','Near Airport Road','9800000060',80012,'Bihar',60),
(CURRENT_TIMESTAMP,60,CURRENT_TIMESTAMP,60,'Villa 5, Kankarbagh','Patna','Near Market','9800000060',80013,'Bihar',60),

-- USER 61
(CURRENT_TIMESTAMP,61,CURRENT_TIMESTAMP,61,'House No 44, Circular Road','Ranchi','Near City Park','9800000061',83411,'Jharkhand',61),
(CURRENT_TIMESTAMP,61,CURRENT_TIMESTAMP,61,'Plot No 31, Main Road','Ranchi','Near Bus Stand','9800000061',83412,'Jharkhand',61),
(CURRENT_TIMESTAMP,61,CURRENT_TIMESTAMP,61,'Villa 14, Morabadi','Ranchi','Near Stadium','9800000061',83413,'Jharkhand',61),

-- USER 62
(CURRENT_TIMESTAMP,62,CURRENT_TIMESTAMP,62,'No 76, MG Road','Bhopal','Near Metro Station','9800000062',46211,'Madhya Pradesh',62),
(CURRENT_TIMESTAMP,62,CURRENT_TIMESTAMP,62,'House No 59, Arera Colony','Bhopal','Near Market','9800000062',46212,'Madhya Pradesh',62),
(CURRENT_TIMESTAMP,62,CURRENT_TIMESTAMP,62,'Plot No 21, Kolar Road','Bhopal','Near School','9800000062',46213,'Madhya Pradesh',62),

-- USER 63
(CURRENT_TIMESTAMP,63,CURRENT_TIMESTAMP,63,'House No 37, Gomti Nagar','Lucknow','Near City Mall','9800000063',22611,'Uttar Pradesh',63),
(CURRENT_TIMESTAMP,63,CURRENT_TIMESTAMP,63,'Plot No 48, Alambagh','Lucknow','Near Bus Stand','9800000063',22612,'Uttar Pradesh',63),
(CURRENT_TIMESTAMP,63,CURRENT_TIMESTAMP,63,'Villa 18, Indira Nagar','Lucknow','Near Hospital','9800000063',22613,'Uttar Pradesh',63),

-- USER 64
(CURRENT_TIMESTAMP,64,CURRENT_TIMESTAMP,64,'No 65, Civil Lines','Prayagraj','Near High Court','9800000064',21111,'Uttar Pradesh',64),
(CURRENT_TIMESTAMP,64,CURRENT_TIMESTAMP,64,'House No 22, Naini','Prayagraj','Near Bridge','9800000064',21112,'Uttar Pradesh',64),
(CURRENT_TIMESTAMP,64,CURRENT_TIMESTAMP,64,'Plot No 39, Jhunsi','Prayagraj','Near Railway Crossing','9800000064',21113,'Uttar Pradesh',64),

-- USER 65
(CURRENT_TIMESTAMP,65,CURRENT_TIMESTAMP,65,'House No 11, Medical Road','Gorakhpur','Near Medical College','9800000065',27311,'Uttar Pradesh',65),
(CURRENT_TIMESTAMP,65,CURRENT_TIMESTAMP,65,'Plot No 57, Golghar','Gorakhpur','Near Market','9800000065',27312,'Uttar Pradesh',65),
(CURRENT_TIMESTAMP,65,CURRENT_TIMESTAMP,65,'Villa 6, Taramandal','Gorakhpur','Near Temple','9800000065',27313,'Uttar Pradesh',65),

-- USER 66
(CURRENT_TIMESTAMP,66,CURRENT_TIMESTAMP,66,'House No 43, Pandri Road','Raipur','Near Wholesale Market','9800000066',49211,'Chhattisgarh',66),
(CURRENT_TIMESTAMP,66,CURRENT_TIMESTAMP,66,'Plot No 36, Shankar Nagar','Raipur','Near School','9800000066',49212,'Chhattisgarh',66),
(CURRENT_TIMESTAMP,66,CURRENT_TIMESTAMP,66,'Villa 16, VIP Road','Raipur','Near Airport','9800000066',49213,'Chhattisgarh',66),

-- USER 67
(CURRENT_TIMESTAMP,67,CURRENT_TIMESTAMP,67,'No 52, Hill Cart Road','Siliguri','Near Railway Junction','9800000067',73411,'West Bengal',67),
(CURRENT_TIMESTAMP,67,CURRENT_TIMESTAMP,67,'House No 27, Sevoke Road','Siliguri','Near Bus Stand','9800000067',73412,'West Bengal',67),
(CURRENT_TIMESTAMP,67,CURRENT_TIMESTAMP,67,'Plot No 18, Matigara','Siliguri','Near Airport','9800000067',73413,'West Bengal',67),

-- USER 68
(CURRENT_TIMESTAMP,68,CURRENT_TIMESTAMP,68,'House No 33, GS Road','Guwahati','Near Dispur','9800000068',78111,'Assam',68),
(CURRENT_TIMESTAMP,68,CURRENT_TIMESTAMP,68,'Plot No 45, Zoo Road','Guwahati','Near Zoo','9800000068',78112,'Assam',68),
(CURRENT_TIMESTAMP,68,CURRENT_TIMESTAMP,68,'Villa 9, Beltola','Guwahati','Near Market','9800000068',78113,'Assam',68),

-- USER 69
(CURRENT_TIMESTAMP,69,CURRENT_TIMESTAMP,69,'House No 21, Secretariat Road','Imphal','Near Secretariat','9800000069',79511,'Manipur',69),
(CURRENT_TIMESTAMP,69,CURRENT_TIMESTAMP,69,'Plot No 34, Uripok','Imphal','Near School','9800000069',79512,'Manipur',69),
(CURRENT_TIMESTAMP,69,CURRENT_TIMESTAMP,69,'Villa 4, Singjamei','Imphal','Near Market','9800000069',79513,'Manipur',69),

-- USER 70
(CURRENT_TIMESTAMP,70,CURRENT_TIMESTAMP,70,'House No 17, Police Bazar','Shillong','Near Market','9800000070',79311,'Meghalaya',70),
(CURRENT_TIMESTAMP,70,CURRENT_TIMESTAMP,70,'Plot No 26, Laitumkhrah','Shillong','Near School','9800000070',79312,'Meghalaya',70),
(CURRENT_TIMESTAMP,70,CURRENT_TIMESTAMP,70,'Villa 7, Mawlai','Shillong','Near Church','9800000070',79313,'Meghalaya',70),

-- USER 71
(CURRENT_TIMESTAMP,71,CURRENT_TIMESTAMP,71,'House No 24, Circular Road','Gangtok','Near MG Marg','9800000071',73711,'Sikkim',71),
(CURRENT_TIMESTAMP,71,CURRENT_TIMESTAMP,71,'Plot No 12, Deorali','Gangtok','Near School','9800000071',73712,'Sikkim',71),
(CURRENT_TIMESTAMP,71,CURRENT_TIMESTAMP,71,'Villa 3, Tadong','Gangtok','Near College','9800000071',73713,'Sikkim',71),

-- USER 72
(CURRENT_TIMESTAMP,72,CURRENT_TIMESTAMP,72,'House No 36, GS Road','Agartala','Near City Center','9800000072',79911,'Tripura',72),
(CURRENT_TIMESTAMP,72,CURRENT_TIMESTAMP,72,'Plot No 41, Jogendranagar','Agartala','Near Bus Stand','9800000072',79912,'Tripura',72),
(CURRENT_TIMESTAMP,72,CURRENT_TIMESTAMP,72,'Villa 8, Battala','Agartala','Near Market','9800000072',79913,'Tripura',72),

-- USER 73
(CURRENT_TIMESTAMP,73,CURRENT_TIMESTAMP,73,'No 55, RK Mission Road','Aizawl','Near Hospital','9800000073',79611,'Mizoram',73),
(CURRENT_TIMESTAMP,73,CURRENT_TIMESTAMP,73,'House No 18, Chaltlang','Aizawl','Near School','9800000073',79612,'Mizoram',73),
(CURRENT_TIMESTAMP,73,CURRENT_TIMESTAMP,73,'Villa 6, Durtlang','Aizawl','Near Hill View','9800000073',79613,'Mizoram',73),

-- USER 74
(CURRENT_TIMESTAMP,74,CURRENT_TIMESTAMP,74,'House No 29, Secretariat Road','Kohima','Near Secretariat','9800000074',79711,'Nagaland',74),
(CURRENT_TIMESTAMP,74,CURRENT_TIMESTAMP,74,'Plot No 14, Meriema','Kohima','Near Village Road','9800000074',79712,'Nagaland',74),
(CURRENT_TIMESTAMP,74,CURRENT_TIMESTAMP,74,'Villa 5, High School Area','Kohima','Near School','9800000074',79713,'Nagaland',74),

-- USER 75
(CURRENT_TIMESTAMP,75,CURRENT_TIMESTAMP,75,'House No 47, Exhibition Road','Patna','Near Gandhi Maidan','9800000075',80021,'Bihar',75),
(CURRENT_TIMESTAMP,75,CURRENT_TIMESTAMP,75,'Plot No 33, Rajendra Nagar','Patna','Near Park','9800000075',80022,'Bihar',75),
(CURRENT_TIMESTAMP,75,CURRENT_TIMESTAMP,75,'Villa 12, Bailey Road','Patna','Near Airport','9800000075',80023,'Bihar',75),

-- USER 76
(CURRENT_TIMESTAMP,76,CURRENT_TIMESTAMP,76,'House No 16, Ashok Nagar','Ranchi','Near Water Tank','9800000076',83421,'Jharkhand',76),
(CURRENT_TIMESTAMP,76,CURRENT_TIMESTAMP,76,'Plot No 52, Kanke Road','Ranchi','Near College','9800000076',83422,'Jharkhand',76),
(CURRENT_TIMESTAMP,76,CURRENT_TIMESTAMP,76,'Villa 9, Bariatu','Ranchi','Near Hospital','9800000076',83423,'Jharkhand',76),

-- USER 77
(CURRENT_TIMESTAMP,77,CURRENT_TIMESTAMP,77,'House No 39, Alkapuri','Vadodara','Near Mall','9800000077',39011,'Gujarat',77),
(CURRENT_TIMESTAMP,77,CURRENT_TIMESTAMP,77,'Plot No 27, Gotri Road','Vadodara','Near School','9800000077',39012,'Gujarat',77),
(CURRENT_TIMESTAMP,77,CURRENT_TIMESTAMP,77,'Villa 18, Vasna','Vadodara','Near Lake','9800000077',39013,'Gujarat',77),

-- USER 78
(CURRENT_TIMESTAMP,78,CURRENT_TIMESTAMP,78,'House No 22, Jail Road','Nashik','Near Market','9800000078',42211,'Maharashtra',78),
(CURRENT_TIMESTAMP,78,CURRENT_TIMESTAMP,78,'Plot No 49, College Road','Nashik','Near College','9800000078',42212,'Maharashtra',78),
(CURRENT_TIMESTAMP,78,CURRENT_TIMESTAMP,78,'Villa 7, Gangapur Road','Nashik','Near Dam Road','9800000078',42213,'Maharashtra',78),

-- USER 79
(CURRENT_TIMESTAMP,79,CURRENT_TIMESTAMP,79,'House No 61, Bypass Road','Madurai','Near Temple','9800000079',62511,'Tamil Nadu',79),
(CURRENT_TIMESTAMP,79,CURRENT_TIMESTAMP,79,'Plot No 34, KK Nagar','Madurai','Near School','9800000079',62512,'Tamil Nadu',79),
(CURRENT_TIMESTAMP,79,CURRENT_TIMESTAMP,79,'Villa 10, Anna Nagar','Madurai','Near Hospital','9800000079',62513,'Tamil Nadu',79),

-- USER 80
(CURRENT_TIMESTAMP,80,CURRENT_TIMESTAMP,80,'House No 28, Palayam Road','Thiruvananthapuram','Near Secretariat','9800000080',69511,'Kerala',80),
(CURRENT_TIMESTAMP,80,CURRENT_TIMESTAMP,80,'Plot No 45, Kowdiar','Thiruvananthapuram','Near Palace','9800000080',69512,'Kerala',80),
(CURRENT_TIMESTAMP,80,CURRENT_TIMESTAMP,80,'Villa 6, Vattiyoorkavu','Thiruvananthapuram','Near Hill Area','9800000080',69513,'Kerala',80),

-- USER 81
(CURRENT_TIMESTAMP,81,CURRENT_TIMESTAMP,81,'House No 19, MI Road','Ajmer','Near Dargah','9800000081',30511,'Rajasthan',81),
(CURRENT_TIMESTAMP,81,CURRENT_TIMESTAMP,81,'Plot No 38, Vaishali Nagar','Ajmer','Near Park','9800000081',30512,'Rajasthan',81),
(CURRENT_TIMESTAMP,81,CURRENT_TIMESTAMP,81,'Villa 5, Pushkar Road','Ajmer','Near Temple','9800000081',30513,'Rajasthan',81),

-- USER 82
(CURRENT_TIMESTAMP,82,CURRENT_TIMESTAMP,82,'House No 42, Clock Tower Road','Jodhpur','Near Market','9800000082',34211,'Rajasthan',82),
(CURRENT_TIMESTAMP,82,CURRENT_TIMESTAMP,82,'Plot No 21, Chopasni','Jodhpur','Near School','9800000082',34212,'Rajasthan',82),
(CURRENT_TIMESTAMP,82,CURRENT_TIMESTAMP,82,'Villa 14, Pal Road','Jodhpur','Near Highway','9800000082',34213,'Rajasthan',82),

-- USER 83
(CURRENT_TIMESTAMP,83,CURRENT_TIMESTAMP,83,'House No 17, University Road','Ujjain','Near University','9800000083',45611,'Madhya Pradesh',83),
(CURRENT_TIMESTAMP,83,CURRENT_TIMESTAMP,83,'Plot No 35, Freeganj','Ujjain','Near Market','9800000083',45612,'Madhya Pradesh',83),
(CURRENT_TIMESTAMP,83,CURRENT_TIMESTAMP,83,'Villa 4, Dewas Road','Ujjain','Near Bypass','9800000083',45613,'Madhya Pradesh',83),

-- USER 84
(CURRENT_TIMESTAMP,84,CURRENT_TIMESTAMP,84,'House No 23, ITI Road','Bareilly','Near Industrial Area','9800000084',24311,'Uttar Pradesh',84),
(CURRENT_TIMESTAMP,84,CURRENT_TIMESTAMP,84,'Plot No 48, Civil Lines','Bareilly','Near Court','9800000084',24312,'Uttar Pradesh',84),
(CURRENT_TIMESTAMP,84,CURRENT_TIMESTAMP,84,'Villa 6, Dohra Road','Bareilly','Near Highway','9800000084',24313,'Uttar Pradesh',84),

-- USER 85
(CURRENT_TIMESTAMP,85,CURRENT_TIMESTAMP,85,'House No 31, Golghar Road','Muzaffarpur','Near Market','9800000085',84211,'Bihar',85),
(CURRENT_TIMESTAMP,85,CURRENT_TIMESTAMP,85,'Plot No 27, Mithanpura','Muzaffarpur','Near School','9800000085',84212,'Bihar',85),
(CURRENT_TIMESTAMP,85,CURRENT_TIMESTAMP,85,'Villa 8, Kanti Road','Muzaffarpur','Near Highway','9800000085',84213,'Bihar',85),

-- USER 86
(CURRENT_TIMESTAMP,86,CURRENT_TIMESTAMP,86,'House No 14, Station Road','Dhanbad','Near Railway Station','9800000086',82611,'Jharkhand',86),
(CURRENT_TIMESTAMP,86,CURRENT_TIMESTAMP,86,'Plot No 56, Bank More','Dhanbad','Near Bank','9800000086',82612,'Jharkhand',86),
(CURRENT_TIMESTAMP,86,CURRENT_TIMESTAMP,86,'Villa 3, Saraidhela','Dhanbad','Near School','9800000086',82613,'Jharkhand',86),

-- USER 87
(CURRENT_TIMESTAMP,87,CURRENT_TIMESTAMP,87,'House No 46, Ring Road','Faridabad','Near Industrial Area','9800000087',12111,'Haryana',87),
(CURRENT_TIMESTAMP,87,CURRENT_TIMESTAMP,87,'Plot No 29, Sector 15','Faridabad','Near Market','9800000087',12112,'Haryana',87),
(CURRENT_TIMESTAMP,87,CURRENT_TIMESTAMP,87,'Villa 11, Surajkund Road','Faridabad','Near Tourist Area','9800000087',12113,'Haryana',87),

-- USER 88
(CURRENT_TIMESTAMP,88,CURRENT_TIMESTAMP,88,'House No 18, Clock Tower','Dehradun','Near City Center','9800000088',24811,'Uttarakhand',88),
(CURRENT_TIMESTAMP,88,CURRENT_TIMESTAMP,88,'Plot No 33, Rajpur Road','Dehradun','Near School','9800000088',24812,'Uttarakhand',88),
(CURRENT_TIMESTAMP,88,CURRENT_TIMESTAMP,88,'Villa 6, Sahastradhara','Dehradun','Near Waterfall','9800000088',24813,'Uttarakhand',88),

-- USER 89
(CURRENT_TIMESTAMP,89,CURRENT_TIMESTAMP,89,'House No 21, Mall Road','Nainital','Near Lake','9800000089',26311,'Uttarakhand',89),
(CURRENT_TIMESTAMP,89,CURRENT_TIMESTAMP,89,'Plot No 14, Tallital','Nainital','Near School','9800000089',26312,'Uttarakhand',89),
(CURRENT_TIMESTAMP,89,CURRENT_TIMESTAMP,89,'Villa 2, Bhowali Road','Nainital','Near Hill View','9800000089',26313,'Uttarakhand',89),

-- USER 90
(CURRENT_TIMESTAMP,90,CURRENT_TIMESTAMP,90,'House No 27, Civil Lines','Aligarh','Near University','9800000090',20211,'Uttar Pradesh',90),
(CURRENT_TIMESTAMP,90,CURRENT_TIMESTAMP,90,'Plot No 42, Ramghat Road','Aligarh','Near Highway','9800000090',20212,'Uttar Pradesh',90),
(CURRENT_TIMESTAMP,90,CURRENT_TIMESTAMP,90,'Villa 5, Sasni Gate','Aligarh','Near Market','9800000090',20213,'Uttar Pradesh',90),

-- USER 91
(CURRENT_TIMESTAMP,91,CURRENT_TIMESTAMP,91,'House No 12, Mall Road','Mathura','Near Krishna Janmabhoomi','9800000091',28111,'Uttar Pradesh',91),
(CURRENT_TIMESTAMP,91,CURRENT_TIMESTAMP,91,'Plot No 36, Govardhan Road','Mathura','Near Temple','9800000091',28112,'Uttar Pradesh',91),
(CURRENT_TIMESTAMP,91,CURRENT_TIMESTAMP,91,'Villa 4, NH2 Bypass','Mathura','Near Highway','9800000091',28113,'Uttar Pradesh',91),

-- USER 92
(CURRENT_TIMESTAMP,92,CURRENT_TIMESTAMP,92,'House No 25, Clock Tower Road','Meerut','Near Market','9800000092',25011,'Uttar Pradesh',92),
(CURRENT_TIMESTAMP,92,CURRENT_TIMESTAMP,92,'Plot No 49, Delhi Road','Meerut','Near Industrial Area','9800000092',25012,'Uttar Pradesh',92),
(CURRENT_TIMESTAMP,92,CURRENT_TIMESTAMP,92,'Villa 7, Shastri Nagar','Meerut','Near School','9800000092',25013,'Uttar Pradesh',92),

-- USER 93
(CURRENT_TIMESTAMP,93,CURRENT_TIMESTAMP,93,'House No 38, Court Road','Saharanpur','Near District Court','9800000093',24711,'Uttar Pradesh',93),
(CURRENT_TIMESTAMP,93,CURRENT_TIMESTAMP,93,'Plot No 22, Dehradun Road','Saharanpur','Near Bus Stand','9800000093',24712,'Uttar Pradesh',93),
(CURRENT_TIMESTAMP,93,CURRENT_TIMESTAMP,93,'Villa 5, Gill Colony','Saharanpur','Near Park','9800000093',24713,'Uttar Pradesh',93),

-- USER 94
(CURRENT_TIMESTAMP,94,CURRENT_TIMESTAMP,94,'House No 41, GT Road','Kanpur','Near Mall','9800000094',20811,'Uttar Pradesh',94),
(CURRENT_TIMESTAMP,94,CURRENT_TIMESTAMP,94,'Plot No 33, Rawatpur','Kanpur','Near University','9800000094',20812,'Uttar Pradesh',94),
(CURRENT_TIMESTAMP,94,CURRENT_TIMESTAMP,94,'Villa 9, Kalyanpur','Kanpur','Near Hospital','9800000094',20813,'Uttar Pradesh',94),

-- USER 95
(CURRENT_TIMESTAMP,95,CURRENT_TIMESTAMP,95,'House No 17, Ashok Nagar','Varanasi','Near Assi Ghat','9800000095',22111,'Uttar Pradesh',95),
(CURRENT_TIMESTAMP,95,CURRENT_TIMESTAMP,95,'Plot No 52, Lanka Road','Varanasi','Near BHU','9800000095',22112,'Uttar Pradesh',95),
(CURRENT_TIMESTAMP,95,CURRENT_TIMESTAMP,95,'Villa 6, Sarnath Road','Varanasi','Near Stupa','9800000095',22113,'Uttar Pradesh',95),

-- USER 96
(CURRENT_TIMESTAMP,96,CURRENT_TIMESTAMP,96,'House No 29, Residency Road','Jhansi','Near Fort','9800000096',28411,'Uttar Pradesh',96),
(CURRENT_TIMESTAMP,96,CURRENT_TIMESTAMP,96,'Plot No 47, Sipri Bazar','Jhansi','Near Market','9800000096',28412,'Uttar Pradesh',96),
(CURRENT_TIMESTAMP,96,CURRENT_TIMESTAMP,96,'Villa 3, Orchha Road','Jhansi','Near Highway','9800000096',28413,'Uttar Pradesh',96),

-- USER 97
(CURRENT_TIMESTAMP,97,CURRENT_TIMESTAMP,97,'House No 16, MG Road','Gwalior','Near Railway Station','9800000097',47411,'Madhya Pradesh',97),
(CURRENT_TIMESTAMP,97,CURRENT_TIMESTAMP,97,'Plot No 28, Lashkar','Gwalior','Near Market','9800000097',47412,'Madhya Pradesh',97),
(CURRENT_TIMESTAMP,97,CURRENT_TIMESTAMP,97,'Villa 11, Thatipur','Gwalior','Near School','9800000097',47413,'Madhya Pradesh',97),

-- USER 98
(CURRENT_TIMESTAMP,98,CURRENT_TIMESTAMP,98,'House No 34, Station Road','Satna','Near Bus Stand','9800000098',48511,'Madhya Pradesh',98),
(CURRENT_TIMESTAMP,98,CURRENT_TIMESTAMP,98,'Plot No 55, Rewa Road','Satna','Near Cement Factory','9800000098',48512,'Madhya Pradesh',98),
(CURRENT_TIMESTAMP,98,CURRENT_TIMESTAMP,98,'Villa 8, Civil Lines','Satna','Near Park','9800000098',48513,'Madhya Pradesh',98),

-- USER 99
(CURRENT_TIMESTAMP,99,CURRENT_TIMESTAMP,99,'House No 23, Sadar Bazar','Jabalpur','Near Market','9800000099',48211,'Madhya Pradesh',99),
(CURRENT_TIMESTAMP,99,CURRENT_TIMESTAMP,99,'Plot No 41, Madan Mahal','Jabalpur','Near Fort','9800000099',48212,'Madhya Pradesh',99),
(CURRENT_TIMESTAMP,99,CURRENT_TIMESTAMP,99,'Villa 5, Tilwara Road','Jabalpur','Near River','9800000099',48213,'Madhya Pradesh',99),

-- USER 100
(CURRENT_TIMESTAMP,100,CURRENT_TIMESTAMP,100,'House No 18, Napier Town','Jabalpur','Near Church','9800000100',48221,'Madhya Pradesh',100),
(CURRENT_TIMESTAMP,100,CURRENT_TIMESTAMP,100,'Plot No 37, Garha Road','Jabalpur','Near School','9800000100',48222,'Madhya Pradesh',100),
(CURRENT_TIMESTAMP,100,CURRENT_TIMESTAMP,100,'Villa 9, Bypass Road','Jabalpur','Near Highway','9800000100',48223,'Madhya Pradesh',100),

-- USER 101
(CURRENT_TIMESTAMP,101,CURRENT_TIMESTAMP,101,'House No 14, Clock Tower','Udaipur','Near Market','9800000101',31321,'Rajasthan',101),
(CURRENT_TIMESTAMP,101,CURRENT_TIMESTAMP,101,'Plot No 26, Savina','Udaipur','Near School','9800000101',31322,'Rajasthan',101),
(CURRENT_TIMESTAMP,101,CURRENT_TIMESTAMP,101,'Villa 7, Shobhagpura','Udaipur','Near Highway','9800000101',31323,'Rajasthan',101),

-- USER 102
(CURRENT_TIMESTAMP,102,CURRENT_TIMESTAMP,102,'House No 35, Station Road','Bhilwara','Near Railway Station','9800000102',31111,'Rajasthan',102),
(CURRENT_TIMESTAMP,102,CURRENT_TIMESTAMP,102,'Plot No 48, Subhash Nagar','Bhilwara','Near School','9800000102',31112,'Rajasthan',102),
(CURRENT_TIMESTAMP,102,CURRENT_TIMESTAMP,102,'Villa 4, Ajmer Road','Bhilwara','Near Highway','9800000102',31113,'Rajasthan',102),

-- USER 103
(CURRENT_TIMESTAMP,103,CURRENT_TIMESTAMP,103,'House No 21, Main Road','Sikar','Near Clock Tower','9800000103',33211,'Rajasthan',103),
(CURRENT_TIMESTAMP,103,CURRENT_TIMESTAMP,103,'Plot No 39, Fatehpur Road','Sikar','Near Market','9800000103',33212,'Rajasthan',103),
(CURRENT_TIMESTAMP,103,CURRENT_TIMESTAMP,103,'Villa 6, Piprali Road','Sikar','Near School','9800000103',33213,'Rajasthan',103),

-- USER 104
(CURRENT_TIMESTAMP,104,CURRENT_TIMESTAMP,104,'House No 11, Mall Road','Alwar','Near City Palace','9800000104',30111,'Rajasthan',104),
(CURRENT_TIMESTAMP,104,CURRENT_TIMESTAMP,104,'Plot No 53, Neemrana','Alwar','Near Industrial Area','9800000104',30112,'Rajasthan',104),
(CURRENT_TIMESTAMP,104,CURRENT_TIMESTAMP,104,'Villa 8, Bypass Road','Alwar','Near Highway','9800000104',30113,'Rajasthan',104),

-- USER 105
(CURRENT_TIMESTAMP,105,CURRENT_TIMESTAMP,105,'House No 27, Station Road','Bikaner','Near Railway Station','9800000105',33411,'Rajasthan',105),
(CURRENT_TIMESTAMP,105,CURRENT_TIMESTAMP,105,'Plot No 44, Lalgarh','Bikaner','Near Fort','9800000105',33412,'Rajasthan',105),
(CURRENT_TIMESTAMP,105,CURRENT_TIMESTAMP,105,'Villa 5, Gajner Road','Bikaner','Near Highway','9800000105',33413,'Rajasthan',105),

-- USER 106
(CURRENT_TIMESTAMP,106,CURRENT_TIMESTAMP,106,'House No 32, Gandhi Nagar','Kota','Near Coaching Hub','9800000106',32411,'Rajasthan',106),
(CURRENT_TIMESTAMP,106,CURRENT_TIMESTAMP,106,'Plot No 29, Kunhari','Kota','Near School','9800000106',32412,'Rajasthan',106),
(CURRENT_TIMESTAMP,106,CURRENT_TIMESTAMP,106,'Villa 9, Bypass Road','Kota','Near Highway','9800000106',32413,'Rajasthan',106),

-- USER 107
(CURRENT_TIMESTAMP,107,CURRENT_TIMESTAMP,107,'House No 19, Mall Road','Haldwani','Near Bus Stand','9800000107',26321,'Uttarakhand',107),
(CURRENT_TIMESTAMP,107,CURRENT_TIMESTAMP,107,'Plot No 46, Kaladhungi Road','Haldwani','Near School','9800000107',26322,'Uttarakhand',107),
(CURRENT_TIMESTAMP,107,CURRENT_TIMESTAMP,107,'Villa 6, Kathgodam','Haldwani','Near Railway Station','9800000107',26323,'Uttarakhand',107),

-- USER 108
(CURRENT_TIMESTAMP,108,CURRENT_TIMESTAMP,108,'House No 23, Cantonment Road','Roorkee','Near IIT','9800000108',24721,'Uttarakhand',108),
(CURRENT_TIMESTAMP,108,CURRENT_TIMESTAMP,108,'Plot No 38, Civil Lines','Roorkee','Near Court','9800000108',24722,'Uttarakhand',108),
(CURRENT_TIMESTAMP,108,CURRENT_TIMESTAMP,108,'Villa 4, Haridwar Road','Roorkee','Near Highway','9800000108',24723,'Uttarakhand',108),

-- USER 109
(CURRENT_TIMESTAMP,109,CURRENT_TIMESTAMP,109,'House No 15, Upper Road','Haridwar','Near Ghat','9800000109',24911,'Uttarakhand',109),
(CURRENT_TIMESTAMP,109,CURRENT_TIMESTAMP,109,'Plot No 27, Jwalapur','Haridwar','Near Market','9800000109',24912,'Uttarakhand',109),
(CURRENT_TIMESTAMP,109,CURRENT_TIMESTAMP,109,'Villa 8, Bypass Road','Haridwar','Near Highway','9800000109',24913,'Uttarakhand',109),

-- USER 110
(CURRENT_TIMESTAMP,110,CURRENT_TIMESTAMP,110,'House No 33, Mall Road','Mussoorie','Near Library Chowk','9800000110',24831,'Uttarakhand',110),
(CURRENT_TIMESTAMP,110,CURRENT_TIMESTAMP,110,'Plot No 19, Landour','Mussoorie','Near Church','9800000110',24832,'Uttarakhand',110),
(CURRENT_TIMESTAMP,110,CURRENT_TIMESTAMP,110,'Villa 5, Bhatta Falls Road','Mussoorie','Near Waterfall','9800000110',24833,'Uttarakhand',110),

-- USER 111
(CURRENT_TIMESTAMP,111,CURRENT_TIMESTAMP,111,'House No 21, Station Road','Rewa','Near Bus Stand','9800000111',48611,'Madhya Pradesh',111),
(CURRENT_TIMESTAMP,111,CURRENT_TIMESTAMP,111,'Plot No 34, Civil Lines','Rewa','Near Collector Office','9800000111',48612,'Madhya Pradesh',111),
(CURRENT_TIMESTAMP,111,CURRENT_TIMESTAMP,111,'Villa 6, Allahabad Road','Rewa','Near Highway','9800000111',48613,'Madhya Pradesh',111),

-- USER 112
(CURRENT_TIMESTAMP,112,CURRENT_TIMESTAMP,112,'House No 18, Civil Lines','Katni','Near Court','9800000112',48311,'Madhya Pradesh',112),
(CURRENT_TIMESTAMP,112,CURRENT_TIMESTAMP,112,'Plot No 41, NH7 Road','Katni','Near Industrial Area','9800000112',48312,'Madhya Pradesh',112),
(CURRENT_TIMESTAMP,112,CURRENT_TIMESTAMP,112,'Villa 4, Sleemnabad Road','Katni','Near River','9800000112',48313,'Madhya Pradesh',112),

-- USER 113
(CURRENT_TIMESTAMP,113,CURRENT_TIMESTAMP,113,'House No 26, MG Road','Chhindwara','Near Market','9800000113',48011,'Madhya Pradesh',113),
(CURRENT_TIMESTAMP,113,CURRENT_TIMESTAMP,113,'Plot No 38, Parasia Road','Chhindwara','Near College','9800000113',48012,'Madhya Pradesh',113),
(CURRENT_TIMESTAMP,113,CURRENT_TIMESTAMP,113,'Villa 9, Nagpur Road','Chhindwara','Near Highway','9800000113',48013,'Madhya Pradesh',113),

-- USER 114
(CURRENT_TIMESTAMP,114,CURRENT_TIMESTAMP,114,'House No 12, Cantonment Road','Sagar','Near Army Area','9800000114',47011,'Madhya Pradesh',114),
(CURRENT_TIMESTAMP,114,CURRENT_TIMESTAMP,114,'Plot No 44, Makronia','Sagar','Near Industrial Area','9800000114',47012,'Madhya Pradesh',114),
(CURRENT_TIMESTAMP,114,CURRENT_TIMESTAMP,114,'Villa 5, Bina Road','Sagar','Near Highway','9800000114',47013,'Madhya Pradesh',114),

-- USER 115
(CURRENT_TIMESTAMP,115,CURRENT_TIMESTAMP,115,'House No 19, Station Road','Damoh','Near Railway Station','9800000115',47021,'Madhya Pradesh',115),
(CURRENT_TIMESTAMP,115,CURRENT_TIMESTAMP,115,'Plot No 29, Jabalpur Road','Damoh','Near Bus Stand','9800000115',47022,'Madhya Pradesh',115),
(CURRENT_TIMESTAMP,115,CURRENT_TIMESTAMP,115,'Villa 3, Hatta Road','Damoh','Near Highway','9800000115',47023,'Madhya Pradesh',115),

-- USER 116
(CURRENT_TIMESTAMP,116,CURRENT_TIMESTAMP,116,'House No 27, Gole Bazar','Seoni','Near Market','9800000116',48021,'Madhya Pradesh',116),
(CURRENT_TIMESTAMP,116,CURRENT_TIMESTAMP,116,'Plot No 46, Nagpur Road','Seoni','Near School','9800000116',48022,'Madhya Pradesh',116),
(CURRENT_TIMESTAMP,116,CURRENT_TIMESTAMP,116,'Villa 6, Lakhnadon Road','Seoni','Near Highway','9800000116',48023,'Madhya Pradesh',116),

-- USER 117
(CURRENT_TIMESTAMP,117,CURRENT_TIMESTAMP,117,'House No 35, City Center','Morena','Near District Office','9800000117',47611,'Madhya Pradesh',117),
(CURRENT_TIMESTAMP,117,CURRENT_TIMESTAMP,117,'Plot No 21, Gwalior Road','Morena','Near Toll Plaza','9800000117',47612,'Madhya Pradesh',117),
(CURRENT_TIMESTAMP,117,CURRENT_TIMESTAMP,117,'Villa 7, Ambah Road','Morena','Near Highway','9800000117',47613,'Madhya Pradesh',117),

-- USER 118
(CURRENT_TIMESTAMP,118,CURRENT_TIMESTAMP,118,'House No 14, Bus Stand Road','Bhind','Near Bus Stand','9800000118',47711,'Madhya Pradesh',118),
(CURRENT_TIMESTAMP,118,CURRENT_TIMESTAMP,118,'Plot No 33, Etawah Road','Bhind','Near School','9800000118',47712,'Madhya Pradesh',118),
(CURRENT_TIMESTAMP,118,CURRENT_TIMESTAMP,118,'Villa 4, Lahar Road','Bhind','Near Highway','9800000118',47713,'Madhya Pradesh',118),

-- USER 119
(CURRENT_TIMESTAMP,119,CURRENT_TIMESTAMP,119,'House No 22, Old City','Shivpuri','Near Fort','9800000119',47311,'Madhya Pradesh',119),
(CURRENT_TIMESTAMP,119,CURRENT_TIMESTAMP,119,'Plot No 41, Pohri Road','Shivpuri','Near Forest Area','9800000119',47312,'Madhya Pradesh',119),
(CURRENT_TIMESTAMP,119,CURRENT_TIMESTAMP,119,'Villa 6, Guna Road','Shivpuri','Near Highway','9800000119',47313,'Madhya Pradesh',119),

-- USER 120
(CURRENT_TIMESTAMP,120,CURRENT_TIMESTAMP,120,'House No 16, Sadar Bazar','Guna','Near Market','9800000120',47321,'Madhya Pradesh',120),
(CURRENT_TIMESTAMP,120,CURRENT_TIMESTAMP,120,'Plot No 27, AB Road','Guna','Near Industrial Area','9800000120',47322,'Madhya Pradesh',120),
(CURRENT_TIMESTAMP,120,CURRENT_TIMESTAMP,120,'Villa 5, Bypass Road','Guna','Near Highway','9800000120',47323,'Madhya Pradesh',120),

-- USER 121
(CURRENT_TIMESTAMP,121,CURRENT_TIMESTAMP,121,'House No 18, Circuit House Road','Neemuch','Near Collectorate','9800000121',45811,'Madhya Pradesh',121),
(CURRENT_TIMESTAMP,121,CURRENT_TIMESTAMP,121,'Plot No 42, Kota Road','Neemuch','Near School','9800000121',45812,'Madhya Pradesh',121),
(CURRENT_TIMESTAMP,121,CURRENT_TIMESTAMP,121,'Villa 4, Bypass Road','Neemuch','Near Highway','9800000121',45813,'Madhya Pradesh',121),

-- USER 122
(CURRENT_TIMESTAMP,122,CURRENT_TIMESTAMP,122,'House No 29, Gandhi Chowk','Mandsaur','Near Market','9800000122',45821,'Madhya Pradesh',122),
(CURRENT_TIMESTAMP,122,CURRENT_TIMESTAMP,122,'Plot No 36, Ratlam Road','Mandsaur','Near College','9800000122',45822,'Madhya Pradesh',122),
(CURRENT_TIMESTAMP,122,CURRENT_TIMESTAMP,122,'Villa 6, Bypass Road','Mandsaur','Near Highway','9800000122',45823,'Madhya Pradesh',122),

-- USER 123
(CURRENT_TIMESTAMP,123,CURRENT_TIMESTAMP,123,'House No 11, Station Road','Ratlam','Near Railway Station','9800000123',45711,'Madhya Pradesh',123),
(CURRENT_TIMESTAMP,123,CURRENT_TIMESTAMP,123,'Plot No 47, Sailana Road','Ratlam','Near School','9800000123',45712,'Madhya Pradesh',123),
(CURRENT_TIMESTAMP,123,CURRENT_TIMESTAMP,123,'Villa 8, Bypass Road','Ratlam','Near Highway','9800000123',45713,'Madhya Pradesh',123),

-- USER 124
(CURRENT_TIMESTAMP,124,CURRENT_TIMESTAMP,124,'House No 24, AB Road','Dewas','Near Industrial Area','9800000124',45511,'Madhya Pradesh',124),
(CURRENT_TIMESTAMP,124,CURRENT_TIMESTAMP,124,'Plot No 32, Itawa Road','Dewas','Near School','9800000124',45512,'Madhya Pradesh',124),
(CURRENT_TIMESTAMP,124,CURRENT_TIMESTAMP,124,'Villa 6, Ujjain Road','Dewas','Near Highway','9800000124',45513,'Madhya Pradesh',124),

-- USER 125
(CURRENT_TIMESTAMP,125,CURRENT_TIMESTAMP,125,'House No 15, Station Road','Sehore','Near Railway Station','9800000125',46611,'Madhya Pradesh',125),
(CURRENT_TIMESTAMP,125,CURRENT_TIMESTAMP,125,'Plot No 43, Bhopal Road','Sehore','Near School','9800000125',46612,'Madhya Pradesh',125),
(CURRENT_TIMESTAMP,125,CURRENT_TIMESTAMP,125,'Villa 5, Ashta Road','Sehore','Near Highway','9800000125',46613,'Madhya Pradesh',125),

-- USER 126
(CURRENT_TIMESTAMP,126,CURRENT_TIMESTAMP,126,'House No 28, Market Road','Hoshangabad','Near Market','9800000126',46111,'Madhya Pradesh',126),
(CURRENT_TIMESTAMP,126,CURRENT_TIMESTAMP,126,'Plot No 39, Harda Road','Hoshangabad','Near School','9800000126',46112,'Madhya Pradesh',126),
(CURRENT_TIMESTAMP,126,CURRENT_TIMESTAMP,126,'Villa 7, Bypass Road','Hoshangabad','Near Highway','9800000126',46113,'Madhya Pradesh',126),

-- USER 127
(CURRENT_TIMESTAMP,127,CURRENT_TIMESTAMP,127,'House No 21, Station Road','Betul','Near Railway Station','9800000127',46011,'Madhya Pradesh',127),
(CURRENT_TIMESTAMP,127,CURRENT_TIMESTAMP,127,'Plot No 44, Itarsi Road','Betul','Near Market','9800000127',46012,'Madhya Pradesh',127),
(CURRENT_TIMESTAMP,127,CURRENT_TIMESTAMP,127,'Villa 4, Multai Road','Betul','Near Highway','9800000127',46013,'Madhya Pradesh',127),

-- USER 128
(CURRENT_TIMESTAMP,128,CURRENT_TIMESTAMP,128,'House No 17, Gandhi Nagar','Balaghat','Near Collector Office','9800000128',48111,'Madhya Pradesh',128),
(CURRENT_TIMESTAMP,128,CURRENT_TIMESTAMP,128,'Plot No 31, Gondia Road','Balaghat','Near School','9800000128',48112,'Madhya Pradesh',128),
(CURRENT_TIMESTAMP,128,CURRENT_TIMESTAMP,128,'Villa 6, Baihar Road','Balaghat','Near Highway','9800000128',48113,'Madhya Pradesh',128),

-- USER 129
(CURRENT_TIMESTAMP,129,CURRENT_TIMESTAMP,129,'House No 13, Main Road','Umaria','Near Bus Stand','9800000129',48411,'Madhya Pradesh',129),
(CURRENT_TIMESTAMP,129,CURRENT_TIMESTAMP,129,'Plot No 25, Shahdol Road','Umaria','Near Forest Office','9800000129',48412,'Madhya Pradesh',129),
(CURRENT_TIMESTAMP,129,CURRENT_TIMESTAMP,129,'Villa 3, Bypass Road','Umaria','Near Highway','9800000129',48413,'Madhya Pradesh',129),

-- USER 130
(CURRENT_TIMESTAMP,130,CURRENT_TIMESTAMP,130,'House No 19, Station Road','Shahdol','Near Railway Station','9800000130',48421,'Madhya Pradesh',130),
(CURRENT_TIMESTAMP,130,CURRENT_TIMESTAMP,130,'Plot No 36, Burhar Road','Shahdol','Near Market','9800000130',48422,'Madhya Pradesh',130),
(CURRENT_TIMESTAMP,130,CURRENT_TIMESTAMP,130,'Villa 5, Bypass Road','Shahdol','Near Highway','9800000130',48423,'Madhya Pradesh',130),

-- USER 131
(CURRENT_TIMESTAMP,131,CURRENT_TIMESTAMP,131,'House No 22, Civil Lines','Satna','Near District Court','9800000131',48511,'Madhya Pradesh',131),
(CURRENT_TIMESTAMP,131,CURRENT_TIMESTAMP,131,'Plot No 41, Rewa Road','Satna','Near Engineering College','9800000131',48512,'Madhya Pradesh',131),
(CURRENT_TIMESTAMP,131,CURRENT_TIMESTAMP,131,'Villa 6, Bypass Road','Satna','Near Highway','9800000131',48513,'Madhya Pradesh',131),

-- USER 132
(CURRENT_TIMESTAMP,132,CURRENT_TIMESTAMP,132,'House No 18, Sadar Bazar','Maihar','Near Temple','9800000132',48521,'Madhya Pradesh',132),
(CURRENT_TIMESTAMP,132,CURRENT_TIMESTAMP,132,'Plot No 27, Panna Road','Maihar','Near Bus Stand','9800000132',48522,'Madhya Pradesh',132),
(CURRENT_TIMESTAMP,132,CURRENT_TIMESTAMP,132,'Villa 4, Bypass Road','Maihar','Near Highway','9800000132',48523,'Madhya Pradesh',132),

-- USER 133
(CURRENT_TIMESTAMP,133,CURRENT_TIMESTAMP,133,'House No 31, City Center','Panna','Near Collector Office','9800000133',48811,'Madhya Pradesh',133),
(CURRENT_TIMESTAMP,133,CURRENT_TIMESTAMP,133,'Plot No 19, Ajaygarh Road','Panna','Near Govt School','9800000133',48812,'Madhya Pradesh',133),
(CURRENT_TIMESTAMP,133,CURRENT_TIMESTAMP,133,'Villa 5, Diamond Road','Panna','Near Highway','9800000133',48813,'Madhya Pradesh',133),

-- USER 134
(CURRENT_TIMESTAMP,134,CURRENT_TIMESTAMP,134,'House No 12, Market Road','Tikamgarh','Near Main Market','9800000134',47211,'Madhya Pradesh',134),
(CURRENT_TIMESTAMP,134,CURRENT_TIMESTAMP,134,'Plot No 34, Jhansi Road','Tikamgarh','Near Bus Depot','9800000134',47212,'Madhya Pradesh',134),
(CURRENT_TIMESTAMP,134,CURRENT_TIMESTAMP,134,'Villa 3, Bypass Road','Tikamgarh','Near Highway','9800000134',47213,'Madhya Pradesh',134),

-- USER 135
(CURRENT_TIMESTAMP,135,CURRENT_TIMESTAMP,135,'House No 26, Station Road','Chhatarpur','Near Railway Station','9800000135',47111,'Madhya Pradesh',135),
(CURRENT_TIMESTAMP,135,CURRENT_TIMESTAMP,135,'Plot No 45, Panna Road','Chhatarpur','Near Polytechnic College','9800000135',47112,'Madhya Pradesh',135),
(CURRENT_TIMESTAMP,135,CURRENT_TIMESTAMP,135,'Villa 7, Bypass Road','Chhatarpur','Near Highway','9800000135',47113,'Madhya Pradesh',135),

-- USER 136
(CURRENT_TIMESTAMP,136,CURRENT_TIMESTAMP,136,'House No 17, Gandhi Nagar','Datia','Near Collector Office','9800000136',47511,'Madhya Pradesh',136),
(CURRENT_TIMESTAMP,136,CURRENT_TIMESTAMP,136,'Plot No 28, Gwalior Road','Datia','Near School','9800000136',47512,'Madhya Pradesh',136),
(CURRENT_TIMESTAMP,136,CURRENT_TIMESTAMP,136,'Villa 4, Bypass Road','Datia','Near Highway','9800000136',47513,'Madhya Pradesh',136),

-- USER 137
(CURRENT_TIMESTAMP,137,CURRENT_TIMESTAMP,137,'House No 21, Civil Lines','Sheopur','Near District Hospital','9800000137',47611,'Madhya Pradesh',137),
(CURRENT_TIMESTAMP,137,CURRENT_TIMESTAMP,137,'Plot No 33, Baroda Road','Sheopur','Near Bus Stand','9800000137',47612,'Madhya Pradesh',137),
(CURRENT_TIMESTAMP,137,CURRENT_TIMESTAMP,137,'Villa 5, Bypass Road','Sheopur','Near Highway','9800000137',47613,'Madhya Pradesh',137),

-- USER 138
(CURRENT_TIMESTAMP,138,CURRENT_TIMESTAMP,138,'House No 14, Main Road','Ashoknagar','Near Tehsil Office','9800000138',47331,'Madhya Pradesh',138),
(CURRENT_TIMESTAMP,138,CURRENT_TIMESTAMP,138,'Plot No 39, Guna Road','Ashoknagar','Near School','9800000138',47332,'Madhya Pradesh',138),
(CURRENT_TIMESTAMP,138,CURRENT_TIMESTAMP,138,'Villa 6, Bypass Road','Ashoknagar','Near Highway','9800000138',47333,'Madhya Pradesh',138),

-- USER 139
(CURRENT_TIMESTAMP,139,CURRENT_TIMESTAMP,139,'House No 23, Sadar Bazar','Raisen','Near Main Market','9800000139',46411,'Madhya Pradesh',139),
(CURRENT_TIMESTAMP,139,CURRENT_TIMESTAMP,139,'Plot No 41, Bhopal Road','Raisen','Near Engineering College','9800000139',46412,'Madhya Pradesh',139),
(CURRENT_TIMESTAMP,139,CURRENT_TIMESTAMP,139,'Villa 5, Bypass Road','Raisen','Near Highway','9800000139',46413,'Madhya Pradesh',139),

-- USER 140
(CURRENT_TIMESTAMP,140,CURRENT_TIMESTAMP,140,'House No 19, Civil Lines','Vidisha','Near Collectorate','9800000140',46421,'Madhya Pradesh',140),
(CURRENT_TIMESTAMP,140,CURRENT_TIMESTAMP,140,'Plot No 27, Sanchi Road','Vidisha','Near Tourist Complex','9800000140',46422,'Madhya Pradesh',140),
(CURRENT_TIMESTAMP,140,CURRENT_TIMESTAMP,140,'Villa 4, Bypass Road','Vidisha','Near Highway','9800000140',46423,'Madhya Pradesh',140),

-- USER 141
(CURRENT_TIMESTAMP,141,CURRENT_TIMESTAMP,141,'House No 16, Gole Bazar','Mandla','Near Market','9800000141',48121,'Madhya Pradesh',141),
(CURRENT_TIMESTAMP,141,CURRENT_TIMESTAMP,141,'Plot No 32, Jabalpur Road','Mandla','Near College','9800000141',48122,'Madhya Pradesh',141),
(CURRENT_TIMESTAMP,141,CURRENT_TIMESTAMP,141,'Villa 5, Bypass Road','Mandla','Near Highway','9800000141',48123,'Madhya Pradesh',141),

-- USER 142
(CURRENT_TIMESTAMP,142,CURRENT_TIMESTAMP,142,'House No 28, Main Road','Dindori','Near Bus Stand','9800000142',48131,'Madhya Pradesh',142),
(CURRENT_TIMESTAMP,142,CURRENT_TIMESTAMP,142,'Plot No 21, Mandla Road','Dindori','Near Govt School','9800000142',48132,'Madhya Pradesh',142),
(CURRENT_TIMESTAMP, 142, CURRENT_TIMESTAMP, 142, 'Villa 3, Bypass Road', 'Dindori', 'Near Highway', '9800000142', 48133, 'Madhya Pradesh', 142),

-- USER 143
(CURRENT_TIMESTAMP,143,CURRENT_TIMESTAMP,143,'House No 11, Civil Lines','Anuppur','Near Collector Office','9800000143',48441,'Madhya Pradesh',143),
(CURRENT_TIMESTAMP,143,CURRENT_TIMESTAMP,143,'Plot No 37, Shahdol Road','Anuppur','Near Power Plant','9800000143',48442,'Madhya Pradesh',143),
(CURRENT_TIMESTAMP,143,CURRENT_TIMESTAMP,143,'Villa 6, Bypass Road','Anuppur','Near Highway','9800000143',48443,'Madhya Pradesh',143),

-- USER 144
(CURRENT_TIMESTAMP,144,CURRENT_TIMESTAMP,144,'House No 24, Station Road','Sidhi','Near Railway Station','9800000144',48621,'Madhya Pradesh',144),
(CURRENT_TIMESTAMP,144,CURRENT_TIMESTAMP,144,'Plot No 29, Rewa Road','Sidhi','Near ITI College','9800000144',48622,'Madhya Pradesh',144),
(CURRENT_TIMESTAMP,144,CURRENT_TIMESTAMP,144,'Villa 5, Bypass Road','Sidhi','Near Highway','9800000144',48623,'Madhya Pradesh',144),

-- USER 145
(CURRENT_TIMESTAMP,145,CURRENT_TIMESTAMP,145,'House No 17, Main Market','Singrauli','Near Coal Office','9800000145',48631,'Madhya Pradesh',145),
(CURRENT_TIMESTAMP,145,CURRENT_TIMESTAMP,145,'Plot No 42, Waidhan Road','Singrauli','Near Power Plant','9800000145',48632,'Madhya Pradesh',145),
(CURRENT_TIMESTAMP,145,CURRENT_TIMESTAMP,145,'Villa 6, Bypass Road','Singrauli','Near Highway','9800000145',48633,'Madhya Pradesh',145),

-- USER 146
(CURRENT_TIMESTAMP,146,CURRENT_TIMESTAMP,146,'House No 15, Old City','Narsinghpur','Near Temple','9800000146',48711,'Madhya Pradesh',146),
(CURRENT_TIMESTAMP,146,CURRENT_TIMESTAMP,146,'Plot No 34, NH44','Narsinghpur','Near Toll Plaza','9800000146',48712,'Madhya Pradesh',146),
(CURRENT_TIMESTAMP,146,CURRENT_TIMESTAMP,146,'Villa 4, Bypass Road','Narsinghpur','Near Highway','9800000146',48712,'Madhya Pradesh',146),

-- USER 147
(CURRENT_TIMESTAMP,147,CURRENT_TIMESTAMP,147,'House No 29, Civil Lines','Harda','Near District Hospital','9800000147',46131,'Madhya Pradesh',147),
(CURRENT_TIMESTAMP,147,CURRENT_TIMESTAMP,147,'Plot No 26, Khandwa Road','Harda','Near Industrial Area','9800000147',46132,'Madhya Pradesh',147),
(CURRENT_TIMESTAMP,147,CURRENT_TIMESTAMP,147,'Villa 5, Bypass Road','Harda','Near Highway','9800000147',46133,'Madhya Pradesh',147),

-- USER 148
(CURRENT_TIMESTAMP,148,CURRENT_TIMESTAMP,148,'House No 13, Main Road','Burhanpur','Near Jama Masjid','9800000148',45011,'Madhya Pradesh',148),
(CURRENT_TIMESTAMP,148,CURRENT_TIMESTAMP,148,'Plot No 38, Asirgarh Road','Burhanpur','Near Fort','9800000148',45012,'Madhya Pradesh',148),
(CURRENT_TIMESTAMP,148,CURRENT_TIMESTAMP,148,'Villa 6, Bypass Road','Burhanpur','Near Highway','9800000148',45013,'Madhya Pradesh',148),

-- USER 149
(CURRENT_TIMESTAMP,149,CURRENT_TIMESTAMP,149,'House No 21, Civil Lines','Khandwa','Near Collector Office','9800000149',45021,'Madhya Pradesh',149),
(CURRENT_TIMESTAMP,149,CURRENT_TIMESTAMP,149,'Plot No 33, Indore Road','Khandwa','Near Engineering College','9800000149',45022,'Madhya Pradesh',149),
(CURRENT_TIMESTAMP,149,CURRENT_TIMESTAMP,149,'Villa 4, Bypass Road','Khandwa','Near Highway','9800000149',45023,'Madhya Pradesh',149),

-- USER 150
(CURRENT_TIMESTAMP,150,CURRENT_TIMESTAMP,150,'House No 18, Station Road','Khargone','Near Railway Station','9800000150',45111,'Madhya Pradesh',150),
(CURRENT_TIMESTAMP,150,CURRENT_TIMESTAMP,150,'Plot No 46, Barwaha Road','Khargone','Near Sugar Mill','9800000150',45112,'Madhya Pradesh',150),
(CURRENT_TIMESTAMP,150,CURRENT_TIMESTAMP,150,'Villa 5, Bypass Road','Khargone','Near Highway','9800000150',45113,'Madhya Pradesh',150),

-- USER 151
(CURRENT_TIMESTAMP,151,CURRENT_TIMESTAMP,151,'House No 14, Civil Lines','Barwani','Near Collector Office','9800000151',45151,'Madhya Pradesh',151),
(CURRENT_TIMESTAMP,151,CURRENT_TIMESTAMP,151,'Plot No 32, Sendhwa Road','Barwani','Near Govt School','9800000151',45152,'Madhya Pradesh',151),
(CURRENT_TIMESTAMP,151,CURRENT_TIMESTAMP,151,'Villa 5, Bypass Road','Barwani','Near Highway','9800000151',45153,'Madhya Pradesh',151),

-- USER 152
(CURRENT_TIMESTAMP,152,CURRENT_TIMESTAMP,152,'House No 21, Main Road','Sendhwa','Near Bus Stand','9800000152',45161,'Madhya Pradesh',152),
(CURRENT_TIMESTAMP,152,CURRENT_TIMESTAMP,152,'Plot No 27, Julwania Road','Sendhwa','Near Market','9800000152',45162,'Madhya Pradesh',152),
(CURRENT_TIMESTAMP,152,CURRENT_TIMESTAMP,152,'Villa 4, Bypass Road','Sendhwa','Near Highway','9800000152',45163,'Madhya Pradesh',152),

-- USER 153
(CURRENT_TIMESTAMP,153,CURRENT_TIMESTAMP,153,'House No 18, Civil Lines','Rajgarh','Near District Court','9800000153',46561,'Madhya Pradesh',153),
(CURRENT_TIMESTAMP,153,CURRENT_TIMESTAMP,153,'Plot No 35, Biaora Road','Rajgarh','Near College','9800000153',46562,'Madhya Pradesh',153),
(CURRENT_TIMESTAMP,153,CURRENT_TIMESTAMP,153,'Villa 6, Bypass Road','Rajgarh','Near Highway','9800000153',46563,'Madhya Pradesh',153),

-- USER 154
(CURRENT_TIMESTAMP,154,CURRENT_TIMESTAMP,154,'House No 25, Station Road','Biaora','Near Railway Station','9800000154',46551,'Madhya Pradesh',154),
(CURRENT_TIMESTAMP,154,CURRENT_TIMESTAMP,154,'Plot No 41, NH46','Biaora','Near Toll Plaza','9800000154',46552,'Madhya Pradesh',154),
(CURRENT_TIMESTAMP,154,CURRENT_TIMESTAMP,154,'Villa 5, Bypass Road','Biaora','Near Highway','9800000154',46553,'Madhya Pradesh',154),

-- USER 155
(CURRENT_TIMESTAMP,155,CURRENT_TIMESTAMP,155,'House No 16, Market Road','Sarni','Near Main Market','9800000155',46041,'Madhya Pradesh',155),
(CURRENT_TIMESTAMP,155,CURRENT_TIMESTAMP,155,'Plot No 29, Betul Road','Sarni','Near Power Plant','9800000155',46042,'Madhya Pradesh',155),
(CURRENT_TIMESTAMP,155,CURRENT_TIMESTAMP,155,'Villa 3, Bypass Road','Sarni','Near Highway','9800000155',46043,'Madhya Pradesh',155),

-- USER 156
(CURRENT_TIMESTAMP,156,CURRENT_TIMESTAMP,156,'House No 19, Main Road','Pandhurna','Near Bus Stand','9800000156',48061,'Madhya Pradesh',156),
(CURRENT_TIMESTAMP,156,CURRENT_TIMESTAMP,156,'Plot No 33, Nagpur Road','Pandhurna','Near College','9800000156',48062,'Madhya Pradesh',156),
(CURRENT_TIMESTAMP,156,CURRENT_TIMESTAMP,156,'Villa 6, Bypass Road','Pandhurna','Near Highway','9800000156',48063,'Madhya Pradesh',156),

-- USER 157
(CURRENT_TIMESTAMP,157,CURRENT_TIMESTAMP,157,'House No 22, Civil Lines','Manawar','Near Tehsil Office','9800000157',45441,'Madhya Pradesh',157),
(CURRENT_TIMESTAMP,157,CURRENT_TIMESTAMP,157,'Plot No 38, Dhar Road','Manawar','Near School','9800000157',45442,'Madhya Pradesh',157),
(CURRENT_TIMESTAMP,157,CURRENT_TIMESTAMP,157,'Villa 4, Bypass Road','Manawar','Near Highway','9800000157',45443,'Madhya Pradesh',157),

-- USER 158
(CURRENT_TIMESTAMP,158,CURRENT_TIMESTAMP,158,'House No 11, Station Road','Dhar','Near Railway Station','9800000158',45411,'Madhya Pradesh',158),
(CURRENT_TIMESTAMP,158,CURRENT_TIMESTAMP,158,'Plot No 44, Mandu Road','Dhar','Near Tourist Complex','9800000158',45412,'Madhya Pradesh',158),
(CURRENT_TIMESTAMP,158,CURRENT_TIMESTAMP,158,'Villa 7, Bypass Road','Dhar','Near Highway','9800000158',45413,'Madhya Pradesh',158),

-- USER 159
(CURRENT_TIMESTAMP,159,CURRENT_TIMESTAMP,159,'House No 28, Gandhi Nagar','Badnagar','Near Govt Hospital','9800000159',45671,'Madhya Pradesh',159),
(CURRENT_TIMESTAMP,159,CURRENT_TIMESTAMP,159,'Plot No 31, Ujjain Road','Badnagar','Near College','9800000159',45672,'Madhya Pradesh',159),
(CURRENT_TIMESTAMP,159,CURRENT_TIMESTAMP,159,'Villa 5, Bypass Road','Badnagar','Near Highway','9800000159',45673,'Madhya Pradesh',159),

-- USER 160
(CURRENT_TIMESTAMP,160,CURRENT_TIMESTAMP,160,'House No 17, Freeganj','Ujjain','Near Mahakal Temple','9800000160',45601,'Madhya Pradesh',160),
(CURRENT_TIMESTAMP,160,CURRENT_TIMESTAMP,160,'Plot No 46, Indore Road','Ujjain','Near Engineering College','9800000160',45602,'Madhya Pradesh',160),
(CURRENT_TIMESTAMP,160,CURRENT_TIMESTAMP,160,'Villa 6, Bypass Road','Ujjain','Near Highway','9800000160',45603,'Madhya Pradesh',160),

-- USER 161
(CURRENT_TIMESTAMP,161,CURRENT_TIMESTAMP,161,'House No 24, Main Road','Mahidpur','Near Bus Stand','9800000161',45631,'Madhya Pradesh',161),
(CURRENT_TIMESTAMP,161,CURRENT_TIMESTAMP,161,'Plot No 29, Tarana Road','Mahidpur','Near School','9800000161',45632,'Madhya Pradesh',161),
(CURRENT_TIMESTAMP,161,CURRENT_TIMESTAMP,161,'Villa 3, Bypass Road','Mahidpur','Near Highway','9800000161',45633,'Madhya Pradesh',161),

-- USER 162
(CURRENT_TIMESTAMP,162,CURRENT_TIMESTAMP,162,'House No 13, Station Road','Tarana','Near Railway Station','9800000162',45641,'Madhya Pradesh',162),
(CURRENT_TIMESTAMP,162,CURRENT_TIMESTAMP,162,'Plot No 35, Ujjain Road','Tarana','Near Govt School','9800000162',45642,'Madhya Pradesh',162),
(CURRENT_TIMESTAMP,162,CURRENT_TIMESTAMP,162,'Villa 4, Bypass Road','Tarana','Near Highway','9800000162',45643,'Madhya Pradesh',162),

-- USER 163
(CURRENT_TIMESTAMP,163,CURRENT_TIMESTAMP,163,'House No 21, Civil Lines','Shajapur','Near District Court','9800000163',46511,'Madhya Pradesh',163),
(CURRENT_TIMESTAMP,163,CURRENT_TIMESTAMP,163,'Plot No 39, Agar Road','Shajapur','Near College','9800000163',46512,'Madhya Pradesh',163),
(CURRENT_TIMESTAMP,163,CURRENT_TIMESTAMP,163,'Villa 6, Bypass Road','Shajapur','Near Highway','9800000163',46513,'Madhya Pradesh',163),

-- USER 164
(CURRENT_TIMESTAMP,164,CURRENT_TIMESTAMP,164,'House No 18, Main Market','Agar','Near Bus Stand','9800000164',46521,'Madhya Pradesh',164),
(CURRENT_TIMESTAMP,164,CURRENT_TIMESTAMP,164,'Plot No 34, Susner Road','Agar','Near School','9800000164',46522,'Madhya Pradesh',164),
(CURRENT_TIMESTAMP,164,CURRENT_TIMESTAMP,164,'Villa 5, Bypass Road','Agar','Near Highway','9800000164',46523,'Madhya Pradesh',164),

-- USER 165
(CURRENT_TIMESTAMP,165,CURRENT_TIMESTAMP,165,'House No 26, Station Road','Susner','Near Railway Station','9800000165',46531,'Madhya Pradesh',165),
(CURRENT_TIMESTAMP,165,CURRENT_TIMESTAMP,165,'Plot No 28, Jhalawar Road','Susner','Near Market','9800000165',46532,'Madhya Pradesh',165),
(CURRENT_TIMESTAMP,165,CURRENT_TIMESTAMP,165,'Villa 4, Bypass Road','Susner','Near Highway','9800000165',46533,'Madhya Pradesh',165),

-- USER 166
(CURRENT_TIMESTAMP,166,CURRENT_TIMESTAMP,166,'House No 15, Civil Lines','Nagda','Near District Hospital','9800000166',45661,'Madhya Pradesh',166),
(CURRENT_TIMESTAMP,166,CURRENT_TIMESTAMP,166,'Plot No 43, Ratlam Road','Nagda','Near Industrial Area','9800000166',45662,'Madhya Pradesh',166),
(CURRENT_TIMESTAMP,166,CURRENT_TIMESTAMP,166,'Villa 6, Bypass Road','Nagda','Near Highway','9800000166',45663,'Madhya Pradesh',166),

-- USER 167
(CURRENT_TIMESTAMP,167,CURRENT_TIMESTAMP,167,'House No 19, Main Road','Jaora','Near Bus Stand','9800000167',45721,'Madhya Pradesh',167),
(CURRENT_TIMESTAMP,167,CURRENT_TIMESTAMP,167,'Plot No 31, Mandsaur Road','Jaora','Near College','9800000167',45722,'Madhya Pradesh',167),
(CURRENT_TIMESTAMP,167,CURRENT_TIMESTAMP,167,'Villa 5, Bypass Road','Jaora','Near Highway','9800000167',45723,'Madhya Pradesh',167),

-- USER 168
(CURRENT_TIMESTAMP,168,CURRENT_TIMESTAMP,168,'House No 12, Station Road','Alot','Near Railway Station','9800000168',45711,'Madhya Pradesh',168),
(CURRENT_TIMESTAMP,168,CURRENT_TIMESTAMP,168,'Plot No 36, Ujjain Road','Alot','Near Govt School','9800000168',45712,'Madhya Pradesh',168),
(CURRENT_TIMESTAMP,168,CURRENT_TIMESTAMP,168,'Villa 4, Bypass Road','Alot','Near Highway','9800000168',45713,'Madhya Pradesh',168),

-- USER 169
(CURRENT_TIMESTAMP,169,CURRENT_TIMESTAMP,169,'House No 23, Civil Lines','Sitamau','Near Tehsil Office','9800000169',45831,'Madhya Pradesh',169),
(CURRENT_TIMESTAMP,169,CURRENT_TIMESTAMP,169,'Plot No 29, Neemuch Road','Sitamau','Near School','9800000169',45832,'Madhya Pradesh',169),
(CURRENT_TIMESTAMP,169,CURRENT_TIMESTAMP,169,'Villa 6, Bypass Road','Sitamau','Near Highway','9800000169',45833,'Madhya Pradesh',169),

-- USER 170
(CURRENT_TIMESTAMP,170,CURRENT_TIMESTAMP,170,'House No 17, Station Road','Malhargarh','Near Railway Station','9800000170',45841,'Madhya Pradesh',170),
(CURRENT_TIMESTAMP,170,CURRENT_TIMESTAMP,170,'Plot No 41, Mandsaur Road','Malhargarh','Near Market','9800000170',45842,'Madhya Pradesh',170),
(CURRENT_TIMESTAMP,170,CURRENT_TIMESTAMP,170,'Villa 5, Bypass Road','Malhargarh','Near Highway','9800000170',45843,'Madhya Pradesh',170),

-- USER 171
(CURRENT_TIMESTAMP,171,CURRENT_TIMESTAMP,171,'House No 14, Civil Lines','Mhow','Near Cantonment Area','9800000171',45341,'Madhya Pradesh',171),
(CURRENT_TIMESTAMP,171,CURRENT_TIMESTAMP,171,'Plot No 36, Indore Road','Mhow','Near Engineering College','9800000171',45342,'Madhya Pradesh',171),
(CURRENT_TIMESTAMP,171,CURRENT_TIMESTAMP,171,'Villa 5, Bypass Road','Mhow','Near Highway','9800000171',45343,'Madhya Pradesh',171),

-- USER 172
(CURRENT_TIMESTAMP,172,CURRENT_TIMESTAMP,172,'House No 21, Station Road','Depalpur','Near Railway Station','9800000172',45311,'Madhya Pradesh',172),
(CURRENT_TIMESTAMP,172,CURRENT_TIMESTAMP,172,'Plot No 29, Indore Road','Depalpur','Near Market','9800000172',45312,'Madhya Pradesh',172),
(CURRENT_TIMESTAMP,172,CURRENT_TIMESTAMP,172,'Villa 4, Bypass Road','Depalpur','Near Highway','9800000172',45313,'Madhya Pradesh',172),

-- USER 173
(CURRENT_TIMESTAMP,173,CURRENT_TIMESTAMP,173,'House No 18, Main Road','Sanwer','Near Bus Stand','9800000173',45321,'Madhya Pradesh',173),
(CURRENT_TIMESTAMP,173,CURRENT_TIMESTAMP,173,'Plot No 41, Ujjain Road','Sanwer','Near Govt School','9800000173',45322,'Madhya Pradesh',173),
(CURRENT_TIMESTAMP,173,CURRENT_TIMESTAMP,173,'Villa 6, Bypass Road','Sanwer','Near Highway','9800000173',45323,'Madhya Pradesh',173),

-- USER 174
(CURRENT_TIMESTAMP,174,CURRENT_TIMESTAMP,174,'House No 23, Civil Lines','Hatod','Near Tehsil Office','9800000174',45331,'Madhya Pradesh',174),
(CURRENT_TIMESTAMP,174,CURRENT_TIMESTAMP,174,'Plot No 35, Indore Road','Hatod','Near Industrial Area','9800000174',45332,'Madhya Pradesh',174),
(CURRENT_TIMESTAMP,174,CURRENT_TIMESTAMP,174,'Villa 5, Bypass Road','Hatod','Near Highway','9800000174',45333,'Madhya Pradesh',174),

-- USER 175
(CURRENT_TIMESTAMP,175,CURRENT_TIMESTAMP,175,'House No 16, Main Market','Rau','Near Bus Stand','9800000175',45344,'Madhya Pradesh',175),
(CURRENT_TIMESTAMP,175,CURRENT_TIMESTAMP,175,'Plot No 28, AB Road','Rau','Near College','9800000175',45345,'Madhya Pradesh',175),
(CURRENT_TIMESTAMP,175,CURRENT_TIMESTAMP,175,'Villa 4, Ring Road','Rau','Near Bypass','9800000175',45346,'Madhya Pradesh',175),

-- USER 176
(CURRENT_TIMESTAMP,176,CURRENT_TIMESTAMP,176,'House No 27, Station Road','Manpur','Near Railway Station','9800000176',45351,'Madhya Pradesh',176),
(CURRENT_TIMESTAMP,176,CURRENT_TIMESTAMP,176,'Plot No 39, Mhow Road','Manpur','Near Govt School','9800000176',45352,'Madhya Pradesh',176),
(CURRENT_TIMESTAMP,176,CURRENT_TIMESTAMP,176,'Villa 3, Bypass Road','Manpur','Near Highway','9800000176',45353,'Madhya Pradesh',176),

-- USER 177
(CURRENT_TIMESTAMP,177,CURRENT_TIMESTAMP,177,'House No 12, Civil Lines','Kukshi','Near District Hospital','9800000177',45401,'Madhya Pradesh',177),
(CURRENT_TIMESTAMP,177,CURRENT_TIMESTAMP,177,'Plot No 44, Dhar Road','Kukshi','Near College','9800000177',45402,'Madhya Pradesh',177),
(CURRENT_TIMESTAMP,177,CURRENT_TIMESTAMP,177,'Villa 6, Bypass Road','Kukshi','Near Highway','9800000177',45403,'Madhya Pradesh',177),

-- USER 178
(CURRENT_TIMESTAMP,178,CURRENT_TIMESTAMP,178,'House No 19, Main Road','Bagh','Near Bus Stand','9800000178',45411,'Madhya Pradesh',178),
(CURRENT_TIMESTAMP,178,CURRENT_TIMESTAMP,178,'Plot No 31, Kukshi Road','Bagh','Near Govt School','9800000178',45412,'Madhya Pradesh',178),
(CURRENT_TIMESTAMP,178,CURRENT_TIMESTAMP,178,'Villa 4, Bypass Road','Bagh','Near Highway','9800000178',45413,'Madhya Pradesh',178),

-- USER 179
(CURRENT_TIMESTAMP,179,CURRENT_TIMESTAMP,179,'House No 24, Civil Lines','Jhabua','Near Collector Office','9800000179',45761,'Madhya Pradesh',179),
(CURRENT_TIMESTAMP,179,CURRENT_TIMESTAMP,179,'Plot No 37, Thandla Road','Jhabua','Near Polytechnic College','9800000179',45762,'Madhya Pradesh',179),
(CURRENT_TIMESTAMP,179,CURRENT_TIMESTAMP,179,'Villa 5, Bypass Road','Jhabua','Near Highway','9800000179',45763,'Madhya Pradesh',179),

-- USER 180
(CURRENT_TIMESTAMP,180,CURRENT_TIMESTAMP,180,'House No 15, Station Road','Thandla','Near Railway Station','9800000180',45771,'Madhya Pradesh',180),
(CURRENT_TIMESTAMP,180,CURRENT_TIMESTAMP,180,'Plot No 29, Jhabua Road','Thandla','Near Market','9800000180',45772,'Madhya Pradesh',180),
(CURRENT_TIMESTAMP,180,CURRENT_TIMESTAMP,180,'Villa 4, Bypass Road','Thandla','Near Highway','9800000180',45773,'Madhya Pradesh',180),

-- USER 181
(CURRENT_TIMESTAMP,181,CURRENT_TIMESTAMP,181,'House No 21, Main Road','Petlawad','Near Bus Stand','9800000181',45781,'Madhya Pradesh',181),
(CURRENT_TIMESTAMP,181,CURRENT_TIMESTAMP,181,'Plot No 33, Meghnagar Road','Petlawad','Near Govt School','9800000181',45782,'Madhya Pradesh',181),
(CURRENT_TIMESTAMP,181,CURRENT_TIMESTAMP,181,'Villa 6, Bypass Road','Petlawad','Near Highway','9800000181',45783,'Madhya Pradesh',181),

-- USER 182
(CURRENT_TIMESTAMP,182,CURRENT_TIMESTAMP,182,'House No 17, Civil Lines','Meghnagar','Near Tehsil Office','9800000182',45791,'Madhya Pradesh',182),
(CURRENT_TIMESTAMP,182,CURRENT_TIMESTAMP,182,'Plot No 41, Dahod Road','Meghnagar','Near College','9800000182',45792,'Madhya Pradesh',182),
(CURRENT_TIMESTAMP,182,CURRENT_TIMESTAMP,182,'Villa 5, Bypass Road','Meghnagar','Near Highway','9800000182',45793,'Madhya Pradesh',182),

-- USER 183
(CURRENT_TIMESTAMP,183,CURRENT_TIMESTAMP,183,'House No 23, Station Road','Alirajpur','Near Railway Station','9800000183',45741,'Madhya Pradesh',183),
(CURRENT_TIMESTAMP,183,CURRENT_TIMESTAMP,183,'Plot No 28, Jobat Road','Alirajpur','Near Govt School','9800000183',45742,'Madhya Pradesh',183),
(CURRENT_TIMESTAMP,183,CURRENT_TIMESTAMP,183,'Villa 4, Bypass Road','Alirajpur','Near Highway','9800000183',45743,'Madhya Pradesh',183),

-- USER 184
(CURRENT_TIMESTAMP,184,CURRENT_TIMESTAMP,184,'House No 19, Civil Lines','Jobat','Near District Hospital','9800000184',45751,'Madhya Pradesh',184),
(CURRENT_TIMESTAMP,184,CURRENT_TIMESTAMP,184,'Plot No 36, Alirajpur Road','Jobat','Near Market','9800000184',45752,'Madhya Pradesh',184),
(CURRENT_TIMESTAMP,184,CURRENT_TIMESTAMP,184,'Villa 5, Bypass Road','Jobat','Near Highway','9800000184',45753,'Madhya Pradesh',184),

-- USER 185
(CURRENT_TIMESTAMP,185,CURRENT_TIMESTAMP,185,'House No 14, Main Road','Sondwa','Near Bus Stand','9800000185',45731,'Madhya Pradesh',185),
(CURRENT_TIMESTAMP,185,CURRENT_TIMESTAMP,185,'Plot No 31, Alirajpur Road','Sondwa','Near Govt School','9800000185',45732,'Madhya Pradesh',185),
(CURRENT_TIMESTAMP,185,CURRENT_TIMESTAMP,185,'Villa 3, Bypass Road','Sondwa','Near Highway','9800000185',45733,'Madhya Pradesh',185),

-- USER 186
(CURRENT_TIMESTAMP,186,CURRENT_TIMESTAMP,186,'House No 22, Station Road','Pipariya','Near Railway Station','9800000186',46151,'Madhya Pradesh',186),
(CURRENT_TIMESTAMP,186,CURRENT_TIMESTAMP,186,'Plot No 45, Sohagpur Road','Pipariya','Near College','9800000186',46152,'Madhya Pradesh',186),
(CURRENT_TIMESTAMP,186,CURRENT_TIMESTAMP,186,'Villa 6, Bypass Road','Pipariya','Near Highway','9800000186',46153,'Madhya Pradesh',186),

-- USER 187
(CURRENT_TIMESTAMP,187,CURRENT_TIMESTAMP,187,'House No 16, Main Market','Sohagpur','Near Bus Stand','9800000187',46141,'Madhya Pradesh',187),
(CURRENT_TIMESTAMP,187,CURRENT_TIMESTAMP,187,'Plot No 27, Pipariya Road','Sohagpur','Near Govt School','9800000187',46142,'Madhya Pradesh',187),
(CURRENT_TIMESTAMP,187,CURRENT_TIMESTAMP,187,'Villa 4, Bypass Road','Sohagpur','Near Highway','9800000187',46143,'Madhya Pradesh',187),

-- USER 188
(CURRENT_TIMESTAMP,188,CURRENT_TIMESTAMP,188,'House No 21, Civil Lines','Itarsi','Near Railway Colony','9800000188',46111,'Madhya Pradesh',188),
(CURRENT_TIMESTAMP,188,CURRENT_TIMESTAMP,188,'Plot No 39, NH69','Itarsi','Near Industrial Area','9800000188',46112,'Madhya Pradesh',188),
(CURRENT_TIMESTAMP,188,CURRENT_TIMESTAMP,188,'Villa 5, Bypass Road','Itarsi','Near Highway','9800000188',46113,'Madhya Pradesh',188),

-- USER 189
(CURRENT_TIMESTAMP,189,CURRENT_TIMESTAMP,189,'House No 18, Station Road','Banapura','Near Railway Station','9800000189',46121,'Madhya Pradesh',189),
(CURRENT_TIMESTAMP,189,CURRENT_TIMESTAMP,189,'Plot No 34, Hoshangabad Road','Banapura','Near Market','9800000189',46122,'Madhya Pradesh',189),
(CURRENT_TIMESTAMP,189,CURRENT_TIMESTAMP,189,'Villa 4, Bypass Road','Banapura','Near Highway','9800000189',46123,'Madhya Pradesh',189),

-- USER 190
(CURRENT_TIMESTAMP,190,CURRENT_TIMESTAMP,190,'House No 25, Main Road','Babai','Near Bus Stand','9800000190',46131,'Madhya Pradesh',190),
(CURRENT_TIMESTAMP,190,CURRENT_TIMESTAMP,190,'Plot No 29, Itarsi Road','Babai','Near Govt School','9800000190',46132,'Madhya Pradesh',190),
(CURRENT_TIMESTAMP,190,CURRENT_TIMESTAMP,190,'Villa 3, Bypass Road','Babai','Near Highway','9800000190',46133,'Madhya Pradesh',190),

-- USER 191
(CURRENT_TIMESTAMP,191,CURRENT_TIMESTAMP,191,'House No 17, Station Road','Hoshangabad','Near Railway Station','9800000191',46111,'Madhya Pradesh',191),
(CURRENT_TIMESTAMP,191,CURRENT_TIMESTAMP,191,'Plot No 42, Itarsi Road','Hoshangabad','Near College','9800000191',46112,'Madhya Pradesh',191),
(CURRENT_TIMESTAMP,191,CURRENT_TIMESTAMP,191,'Villa 5, Bypass Road','Hoshangabad','Near Highway','9800000191',46113,'Madhya Pradesh',191),

-- USER 192
(CURRENT_TIMESTAMP,192,CURRENT_TIMESTAMP,192,'House No 21, Main Market','Seoni Malwa','Near Bus Stand','9800000192',46161,'Madhya Pradesh',192),
(CURRENT_TIMESTAMP,192,CURRENT_TIMESTAMP,192,'Plot No 29, Harda Road','Seoni Malwa','Near Govt School','9800000192',46162,'Madhya Pradesh',192),
(CURRENT_TIMESTAMP,192,CURRENT_TIMESTAMP,192,'Villa 4, Bypass Road','Seoni Malwa','Near Highway','9800000192',46163,'Madhya Pradesh',192),

-- USER 193
(CURRENT_TIMESTAMP,193,CURRENT_TIMESTAMP,193,'House No 15, Station Road','Timarni','Near Railway Station','9800000193',46171,'Madhya Pradesh',193),
(CURRENT_TIMESTAMP,193,CURRENT_TIMESTAMP,193,'Plot No 36, NH69','Timarni','Near Market','9800000193',46172,'Madhya Pradesh',193),
(CURRENT_TIMESTAMP,193,CURRENT_TIMESTAMP,193,'Villa 3, Bypass Road','Timarni','Near Highway','9800000193',46173,'Madhya Pradesh',193),

-- USER 194
(CURRENT_TIMESTAMP,194,CURRENT_TIMESTAMP,194,'House No 23, Civil Lines','Harda','Near District Hospital','9800000194',46151,'Madhya Pradesh',194),
(CURRENT_TIMESTAMP,194,CURRENT_TIMESTAMP,194,'Plot No 41, Khandwa Road','Harda','Near Industrial Area','9800000194',46152,'Madhya Pradesh',194),
(CURRENT_TIMESTAMP,194,CURRENT_TIMESTAMP,194,'Villa 6, Bypass Road','Harda','Near Highway','9800000194',46153,'Madhya Pradesh',194),

-- USER 195
(CURRENT_TIMESTAMP,195,CURRENT_TIMESTAMP,195,'House No 18, Main Road','Khirkiya','Near Bus Stand','9800000195',46181,'Madhya Pradesh',195),
(CURRENT_TIMESTAMP,195,CURRENT_TIMESTAMP,195,'Plot No 27, Harda Road','Khirkiya','Near Govt School','9800000195',46182,'Madhya Pradesh',195),
(CURRENT_TIMESTAMP,195,CURRENT_TIMESTAMP,195,'Villa 4, Bypass Road','Khirkiya','Near Highway','9800000195',46183,'Madhya Pradesh',195),

-- USER 196
(CURRENT_TIMESTAMP,196,CURRENT_TIMESTAMP,196,'House No 12, Station Road','Sirali','Near Railway Station','9800000196',46191,'Madhya Pradesh',196),
(CURRENT_TIMESTAMP,196,CURRENT_TIMESTAMP,196,'Plot No 35, Timarni Road','Sirali','Near Market','9800000196',46192,'Madhya Pradesh',196),
(CURRENT_TIMESTAMP,196,CURRENT_TIMESTAMP,196,'Villa 3, Bypass Road','Sirali','Near Highway','9800000196',46193,'Madhya Pradesh',196),

-- USER 197
(CURRENT_TIMESTAMP,197,CURRENT_TIMESTAMP,197,'House No 24, Main Market','Rehti','Near Bus Stand','9800000197',46621,'Madhya Pradesh',197),
(CURRENT_TIMESTAMP,197,CURRENT_TIMESTAMP,197,'Plot No 39, Bhopal Road','Rehti','Near Govt College','9800000197',46622,'Madhya Pradesh',197),
(CURRENT_TIMESTAMP,197,CURRENT_TIMESTAMP,197,'Villa 5, Bypass Road','Rehti','Near Highway','9800000197',46623,'Madhya Pradesh',197),

-- USER 198
(CURRENT_TIMESTAMP,198,CURRENT_TIMESTAMP,198,'House No 19, Civil Lines','Nasrullaganj','Near Tehsil Office','9800000198',46631,'Madhya Pradesh',198),
(CURRENT_TIMESTAMP,198,CURRENT_TIMESTAMP,198,'Plot No 28, Hoshangabad Road','Nasrullaganj','Near School','9800000198',46632,'Madhya Pradesh',198),
(CURRENT_TIMESTAMP,198,CURRENT_TIMESTAMP,198,'Villa 4, Bypass Road','Nasrullaganj','Near Highway','9800000198',46633,'Madhya Pradesh',198),

-- USER 199
(CURRENT_TIMESTAMP,199,CURRENT_TIMESTAMP,199,'House No 16, Station Road','Budhni','Near Railway Station','9800000199',46641,'Madhya Pradesh',199),
(CURRENT_TIMESTAMP,199,CURRENT_TIMESTAMP,199,'Plot No 34, NH69','Budhni','Near Market','9800000199',46642,'Madhya Pradesh',199),
(CURRENT_TIMESTAMP,199,CURRENT_TIMESTAMP,199,'Villa 3, Bypass Road','Budhni','Near Highway','9800000199',46643,'Madhya Pradesh',199),

-- USER 200
(CURRENT_TIMESTAMP,200,CURRENT_TIMESTAMP,200,'House No 22, Main Road','Ichhawar','Near Bus Stand','9800000200',46651,'Madhya Pradesh',200),
(CURRENT_TIMESTAMP,200,CURRENT_TIMESTAMP,200,'Plot No 31, Sehore Road','Ichhawar','Near Govt School','9800000200',46652,'Madhya Pradesh',200),
(CURRENT_TIMESTAMP,200,CURRENT_TIMESTAMP,200,'Villa 4, Bypass Road','Ichhawar','Near Highway','9800000200',46653,'Madhya Pradesh',200),

-- USER 201
(CURRENT_TIMESTAMP,201,CURRENT_TIMESTAMP,201,'House No 14, Civil Lines','Ashta','Near District Court','9800000201',46661,'Madhya Pradesh',201),
(CURRENT_TIMESTAMP,201,CURRENT_TIMESTAMP,201,'Plot No 37, Shujalpur Road','Ashta','Near College','9800000201',46662,'Madhya Pradesh',201),
(CURRENT_TIMESTAMP,201,CURRENT_TIMESTAMP,201,'Villa 5, Bypass Road','Ashta','Near Highway','9800000201',46663,'Madhya Pradesh',201);





INSERT INTO retailer (created_by, created_on, updated_by, updated_on, company_name, gst_number, pan_no, trade_mark, user_id) VALUES
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'Sunrise Traders', '27ABCDE1234F1Z5', 'ABCDE1234F', 'SunriseTM', 5),
(2, CURRENT_TIMESTAMP, 2, CURRENT_TIMESTAMP, 'GreenLeaf Supplies', '29ABCDE5678G1Z9', 'ABCDE5678G', 'GreenLeafTM', 12),
(3, CURRENT_TIMESTAMP, 3, CURRENT_TIMESTAMP, 'BlueWave Retail', '22ABCDE9012H1Z2', 'ABCDE9012H', 'BlueWaveTM', 27),
(4, CURRENT_TIMESTAMP, 4, CURRENT_TIMESTAMP, 'Starline Enterprises', '24ABCDE3456J1Z4', 'ABCDE3456J', 'StarlineTM', 34),
(5, CURRENT_TIMESTAMP, 5, CURRENT_TIMESTAMP, 'GoldenMart', '21ABCDE7890K1Z3', 'ABCDE7890K', 'GoldenTM', 46),
(6, CURRENT_TIMESTAMP, 6, CURRENT_TIMESTAMP, 'PrimeRetail', '27ABCDE2345L1Z5', 'ABCDE2345L', 'PrimeTM', 53),
(7, CURRENT_TIMESTAMP, 7, CURRENT_TIMESTAMP, 'UrbanBazaar', '29ABCDE6789M1Z9', 'ABCDE6789M', 'UrbanTM', 61),
(8, CURRENT_TIMESTAMP, 8, CURRENT_TIMESTAMP, 'HappyShop', '22ABCDE0123N1Z2', 'ABCDE0123N', 'HappyTM', 78),
(9, CURRENT_TIMESTAMP, 9, CURRENT_TIMESTAMP, 'DailyNeeds Co.', '24ABCDE4567P1Z4', 'ABCDE4567P', 'DailyTM', 84),
(10, CURRENT_TIMESTAMP, 10, CURRENT_TIMESTAMP, 'NextGen Retailers', '21ABCDE8901Q1Z3', 'ABCDE8901Q', 'NextGenTM', 91),
(11, CURRENT_TIMESTAMP, 11, CURRENT_TIMESTAMP, 'Evergreen Mart', '27ABCDE2345R1Z5', 'ABCDE2345R', 'EvergreenTM', 105),
(12, CURRENT_TIMESTAMP, 12, CURRENT_TIMESTAMP, 'Royal Traders', '29ABCDE6789S1Z9', 'ABCDE6789S', 'RoyalTM', 113),
(13, CURRENT_TIMESTAMP, 13, CURRENT_TIMESTAMP, 'SmartShop', '22ABCDE0123T1Z2', 'ABCDE0123T', 'SmartTM', 127),
(14, CURRENT_TIMESTAMP, 14, CURRENT_TIMESTAMP, 'MegaMart', '24ABCDE4567U1Z4', 'ABCDE4567U', 'MegaTM', 134),
(15, CURRENT_TIMESTAMP, 15, CURRENT_TIMESTAMP, 'ValueRetail', '21ABCDE8901V1Z3', 'ABCDE8901V', 'ValueTM', 146),
(16, CURRENT_TIMESTAMP, 16, CURRENT_TIMESTAMP, 'QuickBuy', '27ABCDE2345W1Z5', 'ABCDE2345W', 'QuickTM', 152),
(17, CURRENT_TIMESTAMP, 17, CURRENT_TIMESTAMP, 'CityShop', '29ABCDE6789X1Z9', 'ABCDE6789X', 'CityTM', 163),
(18, CURRENT_TIMESTAMP, 18, CURRENT_TIMESTAMP, 'ShopEase', '22ABCDE0123Y1Z2', 'ABCDE0123Y', 'ShopEaseTM', 171),
(19, CURRENT_TIMESTAMP, 19, CURRENT_TIMESTAMP, 'UrbanKart', '24ABCDE4567Z1Z4', 'ABCDE4567Z', 'UrbanKartTM', 182),
(20, CURRENT_TIMESTAMP, 20, CURRENT_TIMESTAMP, 'DailyBazaar', '21ABCDE8901A1Z3', 'ABCDE8901A', 'DailyBazaarTM', 195),
(21, CURRENT_TIMESTAMP, 21, CURRENT_TIMESTAMP, 'CityMart', '27ABCDE3456B1Z5', 'ABCDE3456B', 'CityMartTM', 7),
(22, CURRENT_TIMESTAMP, 22, CURRENT_TIMESTAMP, 'GreenPlanet', '29ABCDE6789C1Z9', 'ABCDE6789C', 'GreenPlanetTM', 14),
(23, CURRENT_TIMESTAMP, 23, CURRENT_TIMESTAMP, 'FreshMart', '22ABCDE0123D1Z2', 'ABCDE0123D', 'FreshTM', 31),
(24, CURRENT_TIMESTAMP, 24, CURRENT_TIMESTAMP, 'PrimeBazaar', '24ABCDE4567E1Z4', 'ABCDE4567E', 'PrimeBazaarTM', 42),
(25, CURRENT_TIMESTAMP, 25, CURRENT_TIMESTAMP, 'EcoShop', '21ABCDE8901F1Z3', 'ABCDE8901F', 'EcoTM', 55),
(26, CURRENT_TIMESTAMP, 26, CURRENT_TIMESTAMP, 'QuickShop', '27ABCDE2345G1Z5', 'ABCDE2345G', 'QuickShopTM', 63),
(27, CURRENT_TIMESTAMP, 27, CURRENT_TIMESTAMP, 'SuperMart', '29ABCDE6789H1Z9', 'ABCDE6789H', 'SuperTM', 69),
(28, CURRENT_TIMESTAMP, 28, CURRENT_TIMESTAMP, 'HappyMart', '22ABCDE0123I1Z2', 'ABCDE0123I', 'HappyMartTM', 74),
(29, CURRENT_TIMESTAMP, 29, CURRENT_TIMESTAMP, 'UrbanRetail', '24ABCDE4567J1Z4', 'ABCDE4567J', 'UrbanRetailTM', 88),
(30, CURRENT_TIMESTAMP, 30, CURRENT_TIMESTAMP, 'MegaShop', '21ABCDE8901K1Z3', 'ABCDE8901K', 'MegaShopTM', 96),
(31, CURRENT_TIMESTAMP, 31, CURRENT_TIMESTAMP, 'NextMart', '27ABCDE2345L1Z5', 'ABCDE2345L', 'NextMartTM', 101),
(32, CURRENT_TIMESTAMP, 32, CURRENT_TIMESTAMP, 'SmartRetail', '29ABCDE6789M1Z9', 'ABCDE6789M', 'SmartRetailTM', 119),
(33, CURRENT_TIMESTAMP, 33, CURRENT_TIMESTAMP, 'GoldenBazaar', '22ABCDE0123N1Z2', 'ABCDE0123N', 'GoldenBazaarTM', 123),
(34, CURRENT_TIMESTAMP, 34, CURRENT_TIMESTAMP, 'EverMart', '24ABCDE4567P1Z4', 'ABCDE4567P', 'EverMartTM', 136),
(35, CURRENT_TIMESTAMP, 35, CURRENT_TIMESTAMP, 'RoyalMart', '21ABCDE8901Q1Z3', 'ABCDE8901Q', 'RoyalMartTM', 145),
(36, CURRENT_TIMESTAMP, 36, CURRENT_TIMESTAMP, 'CityBazaar', '27ABCDE2345R1Z5', 'ABCDE2345R', 'CityBazaarTM', 153),
(37, CURRENT_TIMESTAMP, 37, CURRENT_TIMESTAMP, 'QuickBazaar', '29ABCDE6789S1Z9', 'ABCDE6789S', 'QuickBazaarTM', 167),
(38, CURRENT_TIMESTAMP, 38, CURRENT_TIMESTAMP, 'FreshShop', '22ABCDE0123T1Z2', 'ABCDE0123T', 'FreshShopTM', 174),
(39, CURRENT_TIMESTAMP, 39, CURRENT_TIMESTAMP, 'SmartBazaar', '24ABCDE4567U1Z4', 'ABCDE4567U', 'SmartBazaarTM', 183),
(40, CURRENT_TIMESTAMP, 40, CURRENT_TIMESTAMP, 'UrbanMart', '21ABCDE8901V1Z3', 'ABCDE8901V', 'UrbanMartTM', 189),
(41, CURRENT_TIMESTAMP, 41, CURRENT_TIMESTAMP, 'DailyMart', '27ABCDE2345W1Z5', 'ABCDE2345W', 'DailyMartTM', 8),
(42, CURRENT_TIMESTAMP, 42, CURRENT_TIMESTAMP, 'CityRetail', '29ABCDE6789X1Z9', 'ABCDE6789X', 'CityRetailTM', 19),
(43, CURRENT_TIMESTAMP, 43, CURRENT_TIMESTAMP, 'QuickRetail', '22ABCDE0123Y1Z2', 'ABCDE0123Y', 'QuickRetailTM', 36),
(44, CURRENT_TIMESTAMP, 44, CURRENT_TIMESTAMP, 'FreshBazaar', '24ABCDE4567Z1Z4', 'ABCDE4567Z', 'FreshBazaarTM', 49),
(45, CURRENT_TIMESTAMP, 45, CURRENT_TIMESTAMP, 'PrimeShop', '21ABCDE8901A1Z3', 'ABCDE8901A', 'PrimeShopTM', 57),
(46, CURRENT_TIMESTAMP, 46, CURRENT_TIMESTAMP, 'SuperRetail', '27ABCDE2345B1Z5', 'ABCDE2345B', 'SuperRetailTM', 66),
(47, CURRENT_TIMESTAMP, 47, CURRENT_TIMESTAMP, 'HappyRetail', '29ABCDE6789C1Z9', 'ABCDE6789C', 'HappyRetailTM', 71),
(48, CURRENT_TIMESTAMP, 48, CURRENT_TIMESTAMP, 'UrbanShop', '22ABCDE0123D1Z2', 'ABCDE0123D', 'UrbanShopTM', 82),
(49, CURRENT_TIMESTAMP, 49, CURRENT_TIMESTAMP, 'MegaBazaar', '24ABCDE4567E1Z4', 'ABCDE4567E', 'MegaBazaarTM', 97),
(50, CURRENT_TIMESTAMP, 50, CURRENT_TIMESTAMP, 'NextRetail', '21ABCDE8901F1Z3', 'ABCDE8901F', 'NextRetailTM', 108),
(50, CURRENT_TIMESTAMP, 50, CURRENT_TIMESTAMP, 'KidsHeaven', '21ABCDE8901F1Z3', 'ABCDE8901F', 'NKidsHeavenTM', 201);



INSERT INTO cart (created_by, created_on, updated_by, updated_on, user_id) VALUES
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 1),
(2, CURRENT_TIMESTAMP, 2, CURRENT_TIMESTAMP, 2),
(3, CURRENT_TIMESTAMP, 3, CURRENT_TIMESTAMP, 3),
(4, CURRENT_TIMESTAMP, 4, CURRENT_TIMESTAMP, 4),
(5, CURRENT_TIMESTAMP, 5, CURRENT_TIMESTAMP, 5),
(6, CURRENT_TIMESTAMP, 6, CURRENT_TIMESTAMP, 6),
(7, CURRENT_TIMESTAMP, 7, CURRENT_TIMESTAMP, 7),
(8, CURRENT_TIMESTAMP, 8, CURRENT_TIMESTAMP, 8),
(9, CURRENT_TIMESTAMP, 9, CURRENT_TIMESTAMP, 9),
(10, CURRENT_TIMESTAMP, 10, CURRENT_TIMESTAMP, 10),
(11, CURRENT_TIMESTAMP, 11, CURRENT_TIMESTAMP, 11),
(12, CURRENT_TIMESTAMP, 12, CURRENT_TIMESTAMP, 12),
(13, CURRENT_TIMESTAMP, 13, CURRENT_TIMESTAMP, 13),
(14, CURRENT_TIMESTAMP, 14, CURRENT_TIMESTAMP, 14),
(15, CURRENT_TIMESTAMP, 15, CURRENT_TIMESTAMP, 15),
(16, CURRENT_TIMESTAMP, 16, CURRENT_TIMESTAMP, 16),
(17, CURRENT_TIMESTAMP, 17, CURRENT_TIMESTAMP, 17),
(18, CURRENT_TIMESTAMP, 18, CURRENT_TIMESTAMP, 18),
(19, CURRENT_TIMESTAMP, 19, CURRENT_TIMESTAMP, 19),
(20, CURRENT_TIMESTAMP, 20, CURRENT_TIMESTAMP, 20),
(21, CURRENT_TIMESTAMP, 21, CURRENT_TIMESTAMP, 21),
(22, CURRENT_TIMESTAMP, 22, CURRENT_TIMESTAMP, 22),
(23, CURRENT_TIMESTAMP, 23, CURRENT_TIMESTAMP, 23),
(24, CURRENT_TIMESTAMP, 24, CURRENT_TIMESTAMP, 24),
(25, CURRENT_TIMESTAMP, 25, CURRENT_TIMESTAMP, 25),
(26, CURRENT_TIMESTAMP, 26, CURRENT_TIMESTAMP, 26),
(27, CURRENT_TIMESTAMP, 27, CURRENT_TIMESTAMP, 27),
(28, CURRENT_TIMESTAMP, 28, CURRENT_TIMESTAMP, 28),
(29, CURRENT_TIMESTAMP, 29, CURRENT_TIMESTAMP, 29),
(30, CURRENT_TIMESTAMP, 30, CURRENT_TIMESTAMP, 30),
(31, CURRENT_TIMESTAMP, 31, CURRENT_TIMESTAMP, 31),
(32, CURRENT_TIMESTAMP, 32, CURRENT_TIMESTAMP, 32),
(33, CURRENT_TIMESTAMP, 33, CURRENT_TIMESTAMP, 33),
(34, CURRENT_TIMESTAMP, 34, CURRENT_TIMESTAMP, 34),
(35, CURRENT_TIMESTAMP, 35, CURRENT_TIMESTAMP, 35),
(36, CURRENT_TIMESTAMP, 36, CURRENT_TIMESTAMP, 36),
(37, CURRENT_TIMESTAMP, 37, CURRENT_TIMESTAMP, 37),
(38, CURRENT_TIMESTAMP, 38, CURRENT_TIMESTAMP, 38),
(39, CURRENT_TIMESTAMP, 39, CURRENT_TIMESTAMP, 39),
(40, CURRENT_TIMESTAMP, 40, CURRENT_TIMESTAMP, 40),
(41, CURRENT_TIMESTAMP, 41, CURRENT_TIMESTAMP, 41),
(42, CURRENT_TIMESTAMP, 42, CURRENT_TIMESTAMP, 42),
(43, CURRENT_TIMESTAMP, 43, CURRENT_TIMESTAMP, 43),
(44, CURRENT_TIMESTAMP, 44, CURRENT_TIMESTAMP, 44),
(45, CURRENT_TIMESTAMP, 45, CURRENT_TIMESTAMP, 45),
(46, CURRENT_TIMESTAMP, 46, CURRENT_TIMESTAMP, 46),
(47, CURRENT_TIMESTAMP, 47, CURRENT_TIMESTAMP, 47),
(48, CURRENT_TIMESTAMP, 48, CURRENT_TIMESTAMP, 48),
(49, CURRENT_TIMESTAMP, 49, CURRENT_TIMESTAMP, 49),
(50, CURRENT_TIMESTAMP, 50, CURRENT_TIMESTAMP, 50),
(51, CURRENT_TIMESTAMP, 51, CURRENT_TIMESTAMP, 51),
(52, CURRENT_TIMESTAMP, 52, CURRENT_TIMESTAMP, 52),
(53, CURRENT_TIMESTAMP, 53, CURRENT_TIMESTAMP, 53),
(54, CURRENT_TIMESTAMP, 54, CURRENT_TIMESTAMP, 54),
(55, CURRENT_TIMESTAMP, 55, CURRENT_TIMESTAMP, 55),
(56, CURRENT_TIMESTAMP, 56, CURRENT_TIMESTAMP, 56),
(57, CURRENT_TIMESTAMP, 57, CURRENT_TIMESTAMP, 57),
(58, CURRENT_TIMESTAMP, 58, CURRENT_TIMESTAMP, 58),
(59, CURRENT_TIMESTAMP, 59, CURRENT_TIMESTAMP, 59),
(60, CURRENT_TIMESTAMP, 60, CURRENT_TIMESTAMP, 60),
(61, CURRENT_TIMESTAMP, 61, CURRENT_TIMESTAMP, 61),
(62, CURRENT_TIMESTAMP, 62, CURRENT_TIMESTAMP, 62),
(63, CURRENT_TIMESTAMP, 63, CURRENT_TIMESTAMP, 63),
(64, CURRENT_TIMESTAMP, 64, CURRENT_TIMESTAMP, 64),
(65, CURRENT_TIMESTAMP, 65, CURRENT_TIMESTAMP, 65),
(66, CURRENT_TIMESTAMP, 66, CURRENT_TIMESTAMP, 66),
(67, CURRENT_TIMESTAMP, 67, CURRENT_TIMESTAMP, 67),
(68, CURRENT_TIMESTAMP, 68, CURRENT_TIMESTAMP, 68),
(69, CURRENT_TIMESTAMP, 69, CURRENT_TIMESTAMP, 69),
(70, CURRENT_TIMESTAMP, 70, CURRENT_TIMESTAMP, 70),
(71, CURRENT_TIMESTAMP, 71, CURRENT_TIMESTAMP, 71),
(72, CURRENT_TIMESTAMP, 72, CURRENT_TIMESTAMP, 72),
(73, CURRENT_TIMESTAMP, 73, CURRENT_TIMESTAMP, 73),
(74, CURRENT_TIMESTAMP, 74, CURRENT_TIMESTAMP, 74),
(75, CURRENT_TIMESTAMP, 75, CURRENT_TIMESTAMP, 75),
(76, CURRENT_TIMESTAMP, 76, CURRENT_TIMESTAMP, 76),
(77, CURRENT_TIMESTAMP, 77, CURRENT_TIMESTAMP, 77),
(78, CURRENT_TIMESTAMP, 78, CURRENT_TIMESTAMP, 78),
(79, CURRENT_TIMESTAMP, 79, CURRENT_TIMESTAMP, 79),
(80, CURRENT_TIMESTAMP, 80, CURRENT_TIMESTAMP, 80),
(81, CURRENT_TIMESTAMP, 81, CURRENT_TIMESTAMP, 81),
(82, CURRENT_TIMESTAMP, 82, CURRENT_TIMESTAMP, 82),
(83, CURRENT_TIMESTAMP, 83, CURRENT_TIMESTAMP, 83),
(84, CURRENT_TIMESTAMP, 84, CURRENT_TIMESTAMP, 84),
(85, CURRENT_TIMESTAMP, 85, CURRENT_TIMESTAMP, 85),
(86, CURRENT_TIMESTAMP, 86, CURRENT_TIMESTAMP, 86),
(87, CURRENT_TIMESTAMP, 87, CURRENT_TIMESTAMP, 87),
(88, CURRENT_TIMESTAMP, 88, CURRENT_TIMESTAMP, 88),
(89, CURRENT_TIMESTAMP, 89, CURRENT_TIMESTAMP, 89),
(90, CURRENT_TIMESTAMP, 90, CURRENT_TIMESTAMP, 90),
(91, CURRENT_TIMESTAMP, 91, CURRENT_TIMESTAMP, 91),
(92, CURRENT_TIMESTAMP, 92, CURRENT_TIMESTAMP, 92),
(93, CURRENT_TIMESTAMP, 93, CURRENT_TIMESTAMP, 93),
(94, CURRENT_TIMESTAMP, 94, CURRENT_TIMESTAMP, 94),
(95, CURRENT_TIMESTAMP, 95, CURRENT_TIMESTAMP, 95),
(96, CURRENT_TIMESTAMP, 96, CURRENT_TIMESTAMP, 96),
(97, CURRENT_TIMESTAMP, 97, CURRENT_TIMESTAMP, 97),
(98, CURRENT_TIMESTAMP, 98, CURRENT_TIMESTAMP, 98),
(99, CURRENT_TIMESTAMP, 99, CURRENT_TIMESTAMP, 99),
(100, CURRENT_TIMESTAMP, 100, CURRENT_TIMESTAMP, 100),
(101, CURRENT_TIMESTAMP, 101, CURRENT_TIMESTAMP, 101),
(102, CURRENT_TIMESTAMP, 102, CURRENT_TIMESTAMP, 102),
(103, CURRENT_TIMESTAMP, 103, CURRENT_TIMESTAMP, 103),
(104, CURRENT_TIMESTAMP, 104, CURRENT_TIMESTAMP, 104),
(105, CURRENT_TIMESTAMP, 105, CURRENT_TIMESTAMP, 105),
(106, CURRENT_TIMESTAMP, 106, CURRENT_TIMESTAMP, 106),
(107, CURRENT_TIMESTAMP, 107, CURRENT_TIMESTAMP, 107),
(108, CURRENT_TIMESTAMP, 108, CURRENT_TIMESTAMP, 108),
(109, CURRENT_TIMESTAMP, 109, CURRENT_TIMESTAMP, 109),
(110, CURRENT_TIMESTAMP, 110, CURRENT_TIMESTAMP, 110),
(111, CURRENT_TIMESTAMP, 111, CURRENT_TIMESTAMP, 111),
(112, CURRENT_TIMESTAMP, 112, CURRENT_TIMESTAMP, 112),
(113, CURRENT_TIMESTAMP, 113, CURRENT_TIMESTAMP, 113),
(114, CURRENT_TIMESTAMP, 114, CURRENT_TIMESTAMP, 114),
(115, CURRENT_TIMESTAMP, 115, CURRENT_TIMESTAMP, 115),
(116, CURRENT_TIMESTAMP, 116, CURRENT_TIMESTAMP, 116),
(117, CURRENT_TIMESTAMP, 117, CURRENT_TIMESTAMP, 117),
(118, CURRENT_TIMESTAMP, 118, CURRENT_TIMESTAMP, 118),
(119, CURRENT_TIMESTAMP, 119, CURRENT_TIMESTAMP, 119),
(120, CURRENT_TIMESTAMP, 120, CURRENT_TIMESTAMP, 120),
(121, CURRENT_TIMESTAMP, 121, CURRENT_TIMESTAMP, 121),
(122, CURRENT_TIMESTAMP, 122, CURRENT_TIMESTAMP, 122),
(123, CURRENT_TIMESTAMP, 123, CURRENT_TIMESTAMP, 123),
(124, CURRENT_TIMESTAMP, 124, CURRENT_TIMESTAMP, 124),
(125, CURRENT_TIMESTAMP, 125, CURRENT_TIMESTAMP, 125),
(126, CURRENT_TIMESTAMP, 126, CURRENT_TIMESTAMP, 126),
(127, CURRENT_TIMESTAMP, 127, CURRENT_TIMESTAMP, 127),
(128, CURRENT_TIMESTAMP, 128, CURRENT_TIMESTAMP, 128),
(129, CURRENT_TIMESTAMP, 129, CURRENT_TIMESTAMP, 129),
(130, CURRENT_TIMESTAMP, 130, CURRENT_TIMESTAMP, 130),
(131, CURRENT_TIMESTAMP, 131, CURRENT_TIMESTAMP, 131),
(132, CURRENT_TIMESTAMP, 132, CURRENT_TIMESTAMP, 132),
(133, CURRENT_TIMESTAMP, 133, CURRENT_TIMESTAMP, 133),
(134, CURRENT_TIMESTAMP, 134, CURRENT_TIMESTAMP, 134),
(135, CURRENT_TIMESTAMP, 135, CURRENT_TIMESTAMP, 135),
(136, CURRENT_TIMESTAMP, 136, CURRENT_TIMESTAMP, 136),
(137, CURRENT_TIMESTAMP, 137, CURRENT_TIMESTAMP, 137),
(138, CURRENT_TIMESTAMP, 138, CURRENT_TIMESTAMP, 138),
(139, CURRENT_TIMESTAMP, 139, CURRENT_TIMESTAMP, 139),
(140, CURRENT_TIMESTAMP, 140, CURRENT_TIMESTAMP, 140),
(141, CURRENT_TIMESTAMP, 141, CURRENT_TIMESTAMP, 141),
(142, CURRENT_TIMESTAMP, 142, CURRENT_TIMESTAMP, 142),
(143, CURRENT_TIMESTAMP, 143, CURRENT_TIMESTAMP, 143),
(144, CURRENT_TIMESTAMP, 144, CURRENT_TIMESTAMP, 144),
(145, CURRENT_TIMESTAMP, 145, CURRENT_TIMESTAMP, 145),
(146, CURRENT_TIMESTAMP, 146, CURRENT_TIMESTAMP, 146),
(147, CURRENT_TIMESTAMP, 147, CURRENT_TIMESTAMP, 147),
(148, CURRENT_TIMESTAMP, 148, CURRENT_TIMESTAMP, 148),
(149, CURRENT_TIMESTAMP, 149, CURRENT_TIMESTAMP, 149),
(150, CURRENT_TIMESTAMP, 150, CURRENT_TIMESTAMP, 150),
(151, CURRENT_TIMESTAMP, 151, CURRENT_TIMESTAMP, 151),
(152, CURRENT_TIMESTAMP, 152, CURRENT_TIMESTAMP, 152),
(153, CURRENT_TIMESTAMP, 153, CURRENT_TIMESTAMP, 153),
(154, CURRENT_TIMESTAMP, 154, CURRENT_TIMESTAMP, 154),
(155, CURRENT_TIMESTAMP, 155, CURRENT_TIMESTAMP, 155),
(156, CURRENT_TIMESTAMP, 156, CURRENT_TIMESTAMP, 156),
(157, CURRENT_TIMESTAMP, 157, CURRENT_TIMESTAMP, 157),
(158, CURRENT_TIMESTAMP, 158, CURRENT_TIMESTAMP, 158),
(159, CURRENT_TIMESTAMP, 159, CURRENT_TIMESTAMP, 159),
(160, CURRENT_TIMESTAMP, 160, CURRENT_TIMESTAMP, 160),
(161, CURRENT_TIMESTAMP, 161, CURRENT_TIMESTAMP, 161),
(162, CURRENT_TIMESTAMP, 162, CURRENT_TIMESTAMP, 162),
(163, CURRENT_TIMESTAMP, 163, CURRENT_TIMESTAMP, 163),
(164, CURRENT_TIMESTAMP, 164, CURRENT_TIMESTAMP, 164),
(165, CURRENT_TIMESTAMP, 165, CURRENT_TIMESTAMP, 165),
(166, CURRENT_TIMESTAMP, 166, CURRENT_TIMESTAMP, 166),
(167, CURRENT_TIMESTAMP, 167, CURRENT_TIMESTAMP, 167),
(168, CURRENT_TIMESTAMP, 168, CURRENT_TIMESTAMP, 168),
(169, CURRENT_TIMESTAMP, 169, CURRENT_TIMESTAMP, 169),
(170, CURRENT_TIMESTAMP, 170, CURRENT_TIMESTAMP, 170),
(171, CURRENT_TIMESTAMP, 171, CURRENT_TIMESTAMP, 171),
(172, CURRENT_TIMESTAMP, 172, CURRENT_TIMESTAMP, 172),
(173, CURRENT_TIMESTAMP, 173, CURRENT_TIMESTAMP, 173),
(174, CURRENT_TIMESTAMP, 174, CURRENT_TIMESTAMP, 174),
(175, CURRENT_TIMESTAMP, 175, CURRENT_TIMESTAMP, 175),
(176, CURRENT_TIMESTAMP, 176, CURRENT_TIMESTAMP, 176),
(177, CURRENT_TIMESTAMP, 177, CURRENT_TIMESTAMP, 177),
(178, CURRENT_TIMESTAMP, 178, CURRENT_TIMESTAMP, 178),
(179, CURRENT_TIMESTAMP, 179, CURRENT_TIMESTAMP, 179),
(180, CURRENT_TIMESTAMP, 180, CURRENT_TIMESTAMP, 180),
(181, CURRENT_TIMESTAMP, 181, CURRENT_TIMESTAMP, 181),
(182, CURRENT_TIMESTAMP, 182, CURRENT_TIMESTAMP, 182),
(183, CURRENT_TIMESTAMP, 183, CURRENT_TIMESTAMP, 183),
(184, CURRENT_TIMESTAMP, 184, CURRENT_TIMESTAMP, 184),
(185, CURRENT_TIMESTAMP, 185, CURRENT_TIMESTAMP, 185),
(186, CURRENT_TIMESTAMP, 186, CURRENT_TIMESTAMP, 186),
(187, CURRENT_TIMESTAMP, 187, CURRENT_TIMESTAMP, 187),
(188, CURRENT_TIMESTAMP, 188, CURRENT_TIMESTAMP, 188),
(189, CURRENT_TIMESTAMP, 189, CURRENT_TIMESTAMP, 189),
(190, CURRENT_TIMESTAMP, 190, CURRENT_TIMESTAMP, 190),
(191, CURRENT_TIMESTAMP, 191, CURRENT_TIMESTAMP, 191),
(192, CURRENT_TIMESTAMP, 192, CURRENT_TIMESTAMP, 192),
(193, CURRENT_TIMESTAMP, 193, CURRENT_TIMESTAMP, 193),
(194, CURRENT_TIMESTAMP, 194, CURRENT_TIMESTAMP, 194),
(195, CURRENT_TIMESTAMP, 195, CURRENT_TIMESTAMP, 195),
(196, CURRENT_TIMESTAMP, 196, CURRENT_TIMESTAMP, 196),
(197, CURRENT_TIMESTAMP, 197, CURRENT_TIMESTAMP, 197),
(198, CURRENT_TIMESTAMP, 198, CURRENT_TIMESTAMP, 198),
(199, CURRENT_TIMESTAMP, 199, CURRENT_TIMESTAMP, 199),
(200, CURRENT_TIMESTAMP, 200, CURRENT_TIMESTAMP, 200),
(201, CURRENT_TIMESTAMP, 201, CURRENT_TIMESTAMP, 201);




INSERT INTO age (age_group) VALUES
('0-6 months'),
('6-12 months'),
('1-2 years'),
('2-3 years'),
('3-4 years'),
('4-5 years'),
('5-6 years'),
('6-7 years'),
('7-8 years'),
('8-9 years'),
('9-10 years'),
('10-11 years'),
('11-12 years'),
('12-13 years'),
('13-14 years'),
('14-15 years'),
('15-16 years');



INSERT INTO colors (color) VALUES
('Red'),
('Blue'),
('Green'),
('Yellow'),
('Pink'),
('Purple'),
('Orange'),
('White'),
('Black'),
('Grey'),
('Light Blue'),
('Light Green'),
('Beige'),
('Brown'),
('Lavender'),
('Mint'),
('Peach'),
('Turquoise');



INSERT INTO category (created_by, created_on, updated_by, updated_on, is_active_status, name) VALUES
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Baby Clothing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Toddler Clothing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Kids Clothing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Boys Clothing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Girls Clothing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Shirts'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'T-Shirts'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Pants'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Shorts'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Leggings'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Skirts'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Dresses'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Jackets'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Sweaters'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Hoodies'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Winter Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Summer Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Swimwear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Ethnic Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Party Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Casual Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Formal Wear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Footwear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Shoes'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Sandals'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Sneakers'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Boots'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Baby Accessories'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Hair Accessories'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Bags & Backpacks'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Watches & Jewelry'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Hats & Caps'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Socks'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Diapering & Baby Care'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'School Supplies'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Toys & Games'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Board Games'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Puzzles'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Stuffed Toys'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Outdoor Toys'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Sports Accessories'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Maternity & Nursing'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Nightwear & Pyjamas'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Innerwear'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Swim Accessories'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Raincoats & Umbrellas'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Sunglasses & Caps'),
(1, CURRENT_TIMESTAMP, 1, CURRENT_TIMESTAMP, 'ACTIVE', 'Travel Accessories');

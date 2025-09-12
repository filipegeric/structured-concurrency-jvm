-- Populate the hotels table with 20 hotels
INSERT INTO hotels (id, name, address, rating, city) VALUES (1, 'Grand Hotel', '123 Main Street', 4.5, 'New York');
INSERT INTO hotels (id, name, address, rating, city) VALUES (2, 'Seaside Resort', '456 Ocean Drive', 4.7, 'Miami');
INSERT INTO hotels (id, name, address, rating, city) VALUES (3, 'Mountain Lodge', '789 Pine Road', 4.2, 'Denver');
INSERT INTO hotels (id, name, address, rating, city) VALUES (4, 'City Center Hotel', '101 Downtown Avenue', 4.0, 'Chicago');
INSERT INTO hotels (id, name, address, rating, city) VALUES (5, 'Luxury Palace', '202 Elite Boulevard', 4.9, 'Los Angeles');
INSERT INTO hotels (id, name, address, rating, city) VALUES (6, 'Cozy Inn', '303 Comfort Lane', 3.8, 'Boston');
INSERT INTO hotels (id, name, address, rating, city) VALUES (7, 'Business Suites', '404 Corporate Street', 4.1, 'San Francisco');
INSERT INTO hotels (id, name, address, rating, city) VALUES (8, 'Historic Hotel', '505 Heritage Road', 4.3, 'Washington DC');
INSERT INTO hotels (id, name, address, rating, city) VALUES (9, 'Beach Resort', '606 Coastal Highway', 4.6, 'San Diego');
INSERT INTO hotels (id, name, address, rating, city) VALUES (10, 'Urban Retreat', '707 City View Terrace', 4.4, 'Seattle');
INSERT INTO hotels (id, name, address, rating, city) VALUES (11, 'Riverside Inn', '808 Waterfront Drive', 3.9, 'New Orleans');
INSERT INTO hotels (id, name, address, rating, city) VALUES (12, 'Desert Oasis', '909 Cactus Road', 4.2, 'Phoenix');
INSERT INTO hotels (id, name, address, rating, city) VALUES (13, 'Metropolitan Hotel', '1010 Central Avenue', 4.5, 'Dallas');
INSERT INTO hotels (id, name, address, rating, city) VALUES (14, 'Skyline Tower', '1111 High Rise Street', 4.7, 'Atlanta');
INSERT INTO hotels (id, name, address, rating, city) VALUES (15, 'Garden Hotel', '1212 Botanical Way', 4.0, 'Portland');
INSERT INTO hotels (id, name, address, rating, city) VALUES (16, 'Harbor View', '1313 Marina Boulevard', 4.3, 'Baltimore');
INSERT INTO hotels (id, name, address, rating, city) VALUES (17, 'Alpine Lodge', '1414 Mountain Pass', 4.1, 'Salt Lake City');
INSERT INTO hotels (id, name, address, rating, city) VALUES (18, 'Sunset Resort', '1515 Beachfront Avenue', 4.8, 'Honolulu');
INSERT INTO hotels (id, name, address, rating, city) VALUES (19, 'Downtown Suites', '1616 Urban Center', 3.9, 'Philadelphia');
INSERT INTO hotels (id, name, address, rating, city) VALUES (20, 'Lakeside Hotel', '1717 Shoreline Drive', 4.4, 'Chicago');



-- Insert reviews for hotels
INSERT INTO reviews (id, author, comment, hotel_id)
VALUES (1, 'John Smith', 'Excellent location and service. The staff was very friendly.', 1),
       (2, 'Emma Davis', 'Clean rooms and great breakfast buffet. Would stay again!', 1),

       (3, 'Michael Johnson', 'Perfect for business trips. Fast wifi and comfortable desk setup.',
        2),
       (4, 'Sarah Wilson', 'Loved the modern amenities and city views.', 2),

       (5, 'David Brown', 'Fantastic beachfront location. Amazing sunset views!', 3),
       (6, 'Lisa Anderson', 'Great value for money. Spacious rooms and helpful staff.', 3),

       (7, 'Robert Taylor', 'Luxury at its finest. The spa services were outstanding.', 4),
       (8, 'Maria Garcia', 'Beautiful architecture and excellent restaurant.', 4),

       (9, 'James Lee', 'Central location, walking distance to major attractions.', 5),
       (10, 'Anna White', 'Comfortable beds and quiet rooms despite city center location.', 5),

       (11, 'William Chen', 'Outstanding service and beautiful pool area.', 6),
       (12, 'Sophie Martin', 'Exceptional dining experience at the hotel restaurant.', 6),

       (13, 'Thomas Wilson', 'Great business center and conference facilities.', 7),
       (14, 'Emily Clark', 'Loved the rooftop bar and lounge area.', 7),

       (15, 'Daniel Kim', 'Perfect family vacation spot. Kids loved the pool.', 8),
       (16, 'Rachel Green', 'Beautiful garden views and peaceful atmosphere.', 8),

       (17, 'Christopher Lee', 'Historic building with modern amenities.', 9),
       (18, 'Julia Roberts', 'Excellent concierge service and room cleanliness.', 9),

       (19, 'Kevin Wang', 'Amazing breakfast selection and coffee.', 10),
       (20, 'Laura Thompson', 'Comfortable rooms and friendly staff.', 10),

       (21, 'Peter Zhang', 'Great gym facilities and spa services.', 11),
       (22, 'Michelle Patel', 'Beautiful lobby and welcoming atmosphere.', 11),

       (23, 'Richard Brown', 'Perfect location for shopping and dining.', 12),
       (24, 'Catherine Jones', 'Luxurious bathroom amenities and comfortable beds.', 12),

       (25, 'Andrew Wilson', 'Excellent business lounge and meeting rooms.', 13),
       (26, 'Isabella Silva', 'Stunning city views from the executive suite.', 13),

       (27, 'George Martinez', 'Fantastic pool and fitness center.', 14),
       (28, 'Victoria Adams', 'Great value and location near attractions.', 14),

       (29, 'Henry Ford', 'Exceptional room service and dining options.', 15),
       (30, 'Olivia Parker', 'Clean, modern rooms with great amenities.', 15),

       (31, 'Samuel Davis', 'Beautiful beach access and water sports.', 16),
       (32, 'Emma Wilson', 'Friendly staff and excellent housekeeping.', 16),

       (33, 'Alexander Lee', 'Perfect for both business and leisure.', 17),
       (34, 'Sophie Brown', 'Amazing spa treatments and wellness center.', 17),

       (35, 'Benjamin Moore', 'Great conference facilities and catering.', 18),
       (36, 'Grace Taylor', 'Wonderful stay with exceptional service.', 18),

       (37, 'Jack Robinson', 'Luxurious rooms with amazing views.', 19),
       (38, 'Ava Martinez', 'Outstanding concierge recommendations.', 19),

       (39, 'Noah Thompson', 'Perfect location and friendly staff.', 20),
       (40, 'Sophia Anderson', 'Excellent amenities and comfortable stay.', 20);

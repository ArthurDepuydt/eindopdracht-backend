INSERT INTO categories (name, description)
VALUES ('Sedans', 'Ruime en betrouwbare klassiekers');

INSERT INTO categories (name, description)
VALUES ('Coupés', 'Sportieve tweedeurs klassiekers');

INSERT INTO cars (license_plate, brand, model, year_of_construction, price_per_day, category_id)
VALUES ('RK45XB', 'Volvo', '240', 1985, 75.00, 1);

INSERT INTO customers (first_name, last_name, date_of_birth, phone, email)
VALUES ('Jan', 'Jansen', '1990-05-14', '0612345678', 'jan.jansen@example.com');

INSERT INTO extras (name, description, price_per_day)
VALUES ('Kinderzitje', 'Geschikt voor kinderen van 1 tot 4 jaar', 10.00);

INSERT INTO reservations (start_date, end_date, total_price, status, customer_id, car_id)
VALUES ('2027-06-10', '2027-06-12', 255.00, 'CONFIRMED', 1, 1);

INSERT INTO reservation_extra (reservation_id, extra_id)
VALUES (1, 1);

INSERT INTO maintenances (start_date, end_date, description, car_id)
VALUES ('2027-03-01', '2027-03-05', 'Grote beurt', 1);
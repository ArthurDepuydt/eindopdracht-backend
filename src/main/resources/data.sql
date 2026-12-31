INSERT INTO categories (name, description)
VALUES ('Sedans', 'Ruime en betrouwbare klassiekers'),
       ('Coupés', 'Sportieve tweedeurs klassiekers'),
       ('Cabriolets', 'Open klassiekers voor zonnige dagen'),
       ('Stationwagens', 'Klassiekers met veel laadruimte'),
       ('Busjes', 'Klassieke busjes voor groepen'),
       ('Limousines', 'Statige klassiekers voor speciale gelegenheden');

INSERT INTO cars (license_plate, brand, model, year_of_construction, price_per_day, category_id)
VALUES ('RK45XB', 'Volvo', '240', 1985, 75.00, 1),
       ('HN82TG', 'Mercedes-Benz', 'W123 200D', 1982, 85.00, 1),
       ('DL7134', 'Alfa Romeo', 'GT 1300 Junior', 1971, 120.00, 2),
       ('FS78VK', 'Ford', 'Capri', 1978, 95.00, 2),
       ('GXTB92', 'Mazda', 'MX-5', 1992, 80.00, 3),
       ('TR7419', 'Triumph', 'Spitfire', 1974, 110.00, 3),
       ('XJ90PD', 'Volvo', '740 Estate', 1990, 70.00, 4),
       ('VW76BS', 'Volkswagen', 'T2', 1976, 140.00, 5),
       ('PG55LN', 'Peugeot', '504', 1979, 65.00, 1);

INSERT INTO customers (first_name, last_name, date_of_birth, phone, email)
VALUES ('Jan', 'Jansen', '1990-05-14', '0612345678', 'jan.jansen@example.com'),
       ('Sofie', 'de Vries', '1985-11-02', '0623456789', 'sofie.devries@example.com'),
       ('Karim', 'Bakker', '1998-03-27', '0634567890', 'karim.bakker@example.com'),
       ('Emma', 'Visser', '1993-08-19', '0645678901', 'emma.visser@example.com'),
       ('Daan', 'Smit', '1979-01-30', '0656789012', 'daan.smit@example.com');

INSERT INTO extras (name, description, price_per_day)
VALUES ('Kinderzitje', 'Geschikt voor kinderen van 1 tot 4 jaar', 10.00),
       ('Navigatie', 'Losse gps met kaarten van Europa', 5.00),
       ('Picknickmand', 'Gevulde mand voor twee personen', 15.00),
       ('Extra bestuurder', 'Tweede bestuurder op het contract', 12.00),
       ('Dakkoffer', 'Extra bagageruimte op het dak', 8.00),
       ('Sneeuwkettingen', 'Voor ritten in de winter', 6.00),
       ('Fietsendrager', 'Geschikt voor twee fietsen', 4.00);

INSERT INTO reservations (start_date, end_date, total_price, status, customer_id, car_id)
VALUES ('2027-06-10', '2027-06-12', 255.00, 'CONFIRMED', 1, 1),
       ('2027-06-20', '2027-06-24', 375.00, 'PENDING', 2, 1),
       ('2027-07-01', '2027-07-03', 240.00, 'CANCELLED', 1, 1),
       ('2026-09-05', '2026-09-07', 291.00, 'COMPLETED', 1, 2),
       ('2027-05-14', '2027-05-16', 420.00, 'CONFIRMED', 2, 3),
       ('2027-05-14', '2027-05-15', 240.00, 'CANCELLED', 3, 3),
       ('2027-07-05', '2027-07-11', 665.00, 'CONFIRMED', 3, 5),
       ('2027-08-01', '2027-08-01', 110.00, 'PENDING', 1, 6),
       ('2027-07-17', '2027-07-30', 2380.00, 'CONFIRMED', 2, 8),
       ('2026-08-10', '2026-08-14', 700.00, 'COMPLETED', 3, 8),
       ('2027-09-10', '2027-09-12', 195.00, 'CANCELLED', 2, 9),
       ('2027-10-04', '2027-10-06', 267.00, 'CANCELLED', 3, 2),
       ('2027-10-18', '2027-10-19', 170.00, 'CANCELLED', 5, 2);

INSERT INTO reservation_extra (reservation_id, extra_id)
VALUES (1, 1),
       (3, 2),
       (4, 4),
       (5, 2),
       (5, 3),
       (7, 3),
       (9, 1),
       (9, 4),
       (9, 5);

INSERT INTO maintenances (start_date, end_date, description, car_id)
VALUES ('2027-03-01', '2027-03-05', 'Grote beurt', 1),
       ('2027-04-12', '2027-04-14', 'Remmen vervangen', 3),
       ('2027-06-07', '2027-06-11', 'Roestbehandeling', 4),
       ('2027-11-01', '2027-11-12', 'Motorrevisie', 8),
       ('2027-06-16', '2027-06-18', 'Banden vervangen', 4),
       ('2027-04-20', '2027-04-22', 'Uitlaat vervangen', 3);
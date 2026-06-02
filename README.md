# 🏭 Yolbulan Çelik - Kantar ve Lojistik Mikroservisi

Bu proje, Yolbulan Çelik A.Ş. dijital dönüşüm mimarisinin Kantar ve Lojistik bağlamını (Bounded Context) yöneten mikroservistir. Domain-Driven Design (DDD) prensipleriyle geliştirilmiş olup, dış sistemlerle asenkron iletişim için Transactional Outbox Pattern ve RabbitMQ kullanmaktadır.

## 🚀 Kullanılan Teknolojiler
* **Java 21** & **Spring Boot 3.x**
* **Veritabanı:** PostgreSQL
* **Mesajlaşma (Message Broker):** RabbitMQ
* **ORM:** Spring Data JPA / Hibernate
* **Mimari:** Domain-Driven Design (DDD), Event-Driven Architecture, Outbox Pattern
* **Konteynerizasyon:** Docker & Docker Compose

## 🏗 Mimari Yaklaşım ve Özellikler
1. **Zengin Domain Modeli (Rich Domain Model):** İş kuralları servis katmanında değil, `KantarKaydi`, `Plaka` ve `Tonaj` gibi Entity ve Value Object'lerin kendi içerisinde kapsüllenmiştir.
2. **Transactional Outbox Pattern:** Kantar çıkış işlemi veritabanına yazılırken, Fatura servisine gidecek mesaj da aynı transaction içerisinde `outbox_mesajlari` tablosuna yazılır. Bir arka plan işçisi (Scheduler) bu mesajları güvenle RabbitMQ'ya taşır. Veri kaybı (Dual-Write problemi) %100 engellenmiştir.

## 🛠 Kurulum ve Çalıştırma

### 1. Ortam Değişkenleri (.env)
Proje kök dizininde bir `.env` dosyası oluşturun ve şu değerleri girin:
```env
DB_NAME=kantar_db
DB_USER=yolbulan
DB_PASSWORD=cokGizliSifre123
DB_PORT=5432
RABBITMQ_PORT=5672
RABBITMQ_UI_PORT=15672


2. Altyapıyı Ayağa Kaldırma (PostgreSQL & RabbitMQ)

docker-compose up -d




3. Uygulamayı Çalıştırma
Projeyi IDE üzerinden veya komut satırından çalıştırabilirsiniz:


mvn spring-boot:run



📡 API Uç Noktaları (Endpoints)
POST /api/v1/kantar/giris - Aracı kantara sokar ve dara bilgisini kaydeder.
POST /api/v1/kantar/cikis - Araç çıkışını yapar, brüt ağırlığı kaydeder ve RabbitMQ'ya KantarCikisEvent fırlatır.



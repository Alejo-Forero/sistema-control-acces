db = db.getSiblingDB('EmployeeDB');

print("✔ Eliminando colección employees si existe...");
db.employees.drop();

print("✔ Creando colección employees...");
db.createCollection("employees");

print("✔ Insertando datos iniciales...");
db.employees.insertMany([
    {
        document: "1052345678",
        firstname: "Juan",
        lastname: "Pérez",
        email: "juan.perez@empresa.com.co",
        phone: "3101234567",
        status: true,
        createdAt: new Date(),
        updatedAt: new Date()
    },
    {
        document: "1098765432",
        firstname: "María",
        lastname: "García",
        email: "maria.garcia@empresa.com.co",
        phone: "3209876543",
        status: true,
        createdAt: new Date(),
        updatedAt: new Date()
    },
    {
        document: "1023456789",
        firstname: "Carlos",
        lastname: "López",
        email: "carlos.lopez@empresa.com.co",
        phone: "3151122334",
        status: true,
        createdAt: new Date(),
        updatedAt: new Date()
    }
]);

print("✔ Datos cargados sin error.");

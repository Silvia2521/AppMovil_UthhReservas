<?php
header('Content-Type: application/json');
require_once 'conexion.php';

$correo = $_POST['correo'] ?? '';
$contrasena = $_POST['contrasena'] ?? '';

$sql = "SELECT nombre, Puesto, contrasena, id_TipoEmpleado FROM empleados 
        INNER JOIN puesto ON empleados.id_TipoEmpleado = puesto.idTipoEmpleado
        WHERE correo = :correo";

$stmt = $conn->prepare($sql);
$stmt->bindParam(':correo', $correo);
$stmt->execute();

if ($stmt->rowCount() > 0) {
    $usuario = $stmt->fetch(PDO::FETCH_ASSOC);

    // validar contraseña
    if ($usuario['contrasena'] === $contrasena) {
        echo json_encode([
            "success" => true,
            "nombre" => $usuario["nombre"],
            "rol" => $usuario["Puesto"],
            "id_tipo" => $usuario["id_TipoEmpleado"]
        ]);
    } else {
        echo json_encode([
            "success" => false,
            "error" => "Correo o contraseña incorrectos"
        ]);
    }
} else {
    echo json_encode([
        "success" => false,
        "error" => "Correo o contraseña incorrectos"
    ]);
}
?>

<?php
header('Content-Type: application/json');
require_once 'conexion.php';

$sql = "SELECT 
            r.Folio,
            r.fechaPrestamo,
            r.horaInicio,
            r.horaFin,
            s.nombreSala
        FROM reservas r
        LEFT JOIN salas s ON r.idSala = s.idSala
        WHERE r.estadoReserva = 'Activa'
        ORDER BY r.fechaPrestamo DESC, r.horaInicio DESC";

$stmt = $conn->prepare($sql);
$stmt->execute();

if ($stmt->rowCount() > 0) {
    $reservas = [];

    while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
        $reservas[] = [
            "folio"        => $row["Folio"],
            "fecha"        => $row["fechaPrestamo"],
            "hora_inicio"  => $row["horaInicio"],
            "hora_fin"     => $row["horaFin"],
            "sala"         => $row["nombreSala"]
        ];
    }

    echo json_encode([
        "success" => true,
        "data" => $reservas
    ]);

} else {
    echo json_encode([
        "success" => true,
        "data" => [],
        "message" => "No hay reservas activas."
    ]);
}
?>

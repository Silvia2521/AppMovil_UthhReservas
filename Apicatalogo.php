<?php
header('Content-Type: application/json; charset=utf-8');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type');

require_once 'conexion.php';
if (file_exists('funciones_imagenes.php')) {
    require_once 'funciones_imagenes.php';
}

if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit;
}

try {
    $check1 = $conn->query("SHOW TABLES LIKE 'salas_biblioteca'")->fetch();
    $check2 = $conn->query("SHOW TABLES LIKE 'info_salas'")->fetch();

    if (!$check1) {
        echo json_encode([], JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
        exit;
    }

    $stmt = $conn->prepare("SELECT idSalaBiblioteca, nombreSala, idImagen, altImagen FROM salas_biblioteca WHERE activo = 1 ORDER BY idSalaBiblioteca");
    $stmt->execute();
    $salas = $stmt->fetchAll(PDO::FETCH_ASSOC);

    $productos = [];

    foreach ($salas as $sala) {
        $id = (int)$sala['idSalaBiblioteca'];
        $titulo = !empty($sala['nombreSala']) ? $sala['nombreSala'] : "Sala #$id";

        $infoStmt = $conn->prepare("SELECT titulo, contenido FROM info_salas WHERE idSalaBiblioteca = :id AND activo = 1 ORDER BY orden LIMIT 2");
        $infoStmt->bindValue(':id', $id, PDO::PARAM_INT);
        $infoStmt->execute();
        $infoItems = $infoStmt->fetchAll(PDO::FETCH_ASSOC);

        $descripcionParts = [];
        foreach ($infoItems as $inf) {
            if (!empty($inf['titulo'])) $descripcionParts[] = $inf['titulo'];
            elseif (!empty($inf['contenido'])) $descripcionParts[] = $inf['contenido'];
        }
        $descripcion = !empty($descripcionParts) ? implode(" · ", $descripcionParts) : "";

        $imagenUrl = null;
        if (!empty($sala['idImagen'])) {
            if (function_exists('obtenerUrlImagen')) {
                $imagenUrl = obtenerUrlImagen($sala['idImagen']);
            } else {
                $protocol = (!empty($_SERVER['HTTPS']) && $_SERVER['HTTPS'] !== 'off') ? "https" : "http";
                $host = $_SERVER['HTTP_HOST'];
                $imagenUrl = $protocol . '://' . $host . '/imagen.php?id=' . intval($sala['idImagen']);
            }
        }

        $productos[] = [
            'id' => $id,
            'titulo' => $titulo,
            'descripcion' => $descripcion,
            'imagenUrl' => $imagenUrl,
            'precio' => null
        ];
    }

    echo json_encode($productos, JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);

} catch (PDOException $e) {
    if (strpos($e->getMessage(), '1146') !== false) {
        echo json_encode([], JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
        exit;
    }
    http_response_code(500);
    echo json_encode(['error' => true, 'message' => $e->getMessage()]);
}

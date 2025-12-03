<?php
header('Content-Type: application/json; charset=utf-8');
header('Access-Control-Allow-Origin: *');

require_once 'conexion.php';

$id = isset($_GET['id']) ? intval($_GET['id']) : 0;
if ($id <= 0) {
    echo json_encode(['error' => true, 'message' => 'id inválido']);
    exit;
}

try {
    $sStmt = $conn->prepare("SELECT idSalaBiblioteca, nombreSala, idImagen FROM salas_biblioteca WHERE idSalaBiblioteca = :id LIMIT 1");
    $sStmt->bindValue(':id', $id, PDO::PARAM_INT);
    $sStmt->execute();
    $sala = $sStmt->fetch(PDO::FETCH_ASSOC);

    if (!$sala) {
        echo json_encode(['error' => true, 'message' => 'Sala no encontrada']);
        exit;
    }

    $titulo = $sala['nombreSala'];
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

    $iStmt = $conn->prepare("SELECT categoria, titulo, contenido FROM info_salas WHERE idSalaBiblioteca = :id AND activo = 1 ORDER BY categoria, orden");
    $iStmt->bindValue(':id', $id, PDO::PARAM_INT);
    $iStmt->execute();
    $items = $iStmt->fetchAll(PDO::FETCH_ASSOC);

    $secciones = [];
    foreach ($items as $it) {
        $cat = $it['categoria'] ?: 'General';
        $texto = !empty($it['titulo']) ? $it['titulo'] : $it['contenido'];
        if (!isset($secciones[$cat])) $secciones[$cat] = [];
        if (!empty($texto)) $secciones[$cat][] = $texto;
    }

    $resultSections = [];
    foreach ($secciones as $cat => $arr) {
        $resultSections[] = [
            'categoria' => $cat,
            'items' => array_values($arr)
        ];
    }

    $out = [
        'id' => intval($sala['idSalaBiblioteca']),
        'titulo' => $titulo,
        'imagenUrl' => $imagenUrl,
        'secciones' => $resultSections
    ];

    echo json_encode($out, JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);

} catch (Exception $e) {
    http_response_code(500);
    echo json_encode(['error' => true, 'message' => $e->getMessage()]);
}

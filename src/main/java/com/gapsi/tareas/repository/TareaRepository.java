package com.gapsi.tareas.repository;

import com.gapsi.tareas.model.Tarea;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class TareaRepository {

    private final Firestore firestore;
    private final String nombreColeccion;

    public TareaRepository(
            Firestore firestore,
            @Value("${app.firestore.coleccion-tareas:tareas}") String nombreColeccion) {
        this.firestore = firestore;
        this.nombreColeccion = nombreColeccion;
    }

    private CollectionReference coleccion() {
        return firestore.collection(nombreColeccion);
    }

    public Tarea guardar(Tarea tarea) {
        try {
            DocumentReference docRef;
            if (tarea.getId() == null || tarea.getId().isBlank()) {
                docRef = coleccion().document();
                tarea.setId(docRef.getId());
            } else {
                docRef = coleccion().document(tarea.getId());
            }
            ApiFuture<WriteResult> future = docRef.set(tarea);
            future.get();
            return tarea;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacion interrumpida al guardar la tarea en Firestore", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Error al guardar la tarea en Firestore", e);
        }
    }

    public List<Tarea> listarTodas() {
        try {
            ApiFuture<QuerySnapshot> future = coleccion().get();
            List<QueryDocumentSnapshot> documentos = future.get().getDocuments();
            List<Tarea> tareas = new ArrayList<>();
            for (QueryDocumentSnapshot doc : documentos) {
                Tarea tarea = doc.toObject(Tarea.class);
                if (tarea != null) {
                    if (tarea.getId() == null || tarea.getId().isBlank()) {
                        tarea.setId(doc.getId());
                    }
                    tareas.add(tarea);
                }
            }
            return tareas;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacion interrumpida al listar tareas en Firestore", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Error al listar tareas en Firestore", e);
        }
    }

    public Optional<Tarea> buscarPorId(String id) {
        try {
            DocumentReference docRef = coleccion().document(id);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            DocumentSnapshot snapshot = future.get();
            if (!snapshot.exists()) {
                return Optional.empty();
            }
            Tarea tarea = snapshot.toObject(Tarea.class);
            if (tarea != null && (tarea.getId() == null || tarea.getId().isBlank())) {
                tarea.setId(snapshot.getId());
            }
            return Optional.ofNullable(tarea);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacion interrumpida al consultar la tarea en Firestore", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Error al consultar la tarea en Firestore", e);
        }
    }

    public void eliminarPorId(String id) {
        try {
            ApiFuture<WriteResult> future = coleccion().document(id).delete();
            future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operacion interrumpida al eliminar la tarea en Firestore", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Error al eliminar la tarea en Firestore", e);
        }
    }
}
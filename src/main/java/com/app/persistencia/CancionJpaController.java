package com.app.persistencia;

import java.util.List;

import com.app.logica.Artista;
import com.app.logica.Cancion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CancionJpaController {

	// "Fábrica" de conexiones con la base de datos.
	// Nos permite crear EntityManager, que son los que realmente hacen el trabajo.
	private EntityManagerFactory emf = null;

	// En el constructor indicamos qué unidad de persistencia usar.
	// El nombre "ejemplojpa" debe coincidir con el que está en persistence.xml.
	public CancionJpaController() {
		emf = Persistence.createEntityManagerFactory("musicabd");
	}

	// Método que devuelve un nuevo EntityManager (una conexión lista para
	// trabajar).
	// Podés pensarlo como: "dame un empleado que se conecte a la BD".
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	// Método para crear (persistir) una Canción en la base de datos.
	public void crear(Cancion canc) {
		EntityManager em = null;
		try {
			// Abrimos la conexión (traemos al empleado).
			em = getEntityManager();

			// Iniciamos la transacción (arranca la promesa de que se hará todo o nada).
			em.getTransaction().begin();

			// Guardamos el objeto Cancion en la base (todavía no confirmado).
			em.persist(canc);

			// Confirmamos la transacción: ahora sí, el dato queda guardado en la BD.
			em.getTransaction().commit();

		} finally {
			// Cerramos la conexión si estaba abierta (el empleado termina su turno).
			if (em != null) {
				em.close();
			}

		}
	}

	public Cancion BuscarUno(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Cancion.class, id);
		} finally {
			em.close();
		}

	}

	public List<Cancion> BuscarTodos() {
		EntityManager em = getEntityManager();
		try {
			return em.createQuery("SELECT a FROM Cancion a", Cancion.class).getResultList();
		} finally {
			em.close();
		}
	}

// EDITAR: modifica una canción que ya existe.
	public void editar(Cancion canc) {
		EntityManager em = null;
		try {
			em = getEntityManager();

			// Iniciamos la transacción.
			em.getTransaction().begin();

			// Actualizamos la canción.
			em.merge(canc);

			// Confirmamos los cambios.
			em.getTransaction().commit();

		} finally {
			// Cerramos la conexión.
			if (em != null) {
				em.close();
			}
		}
	}

// ELIMINAR: borra una canción por su id.
	public void eliminar(int id) {
		EntityManager em = null;
		try {
			em = getEntityManager();

			// Buscamos la canción que queremos eliminar.
			Cancion canc = em.find(Cancion.class, id);

			// Si existe, la eliminamos.
			if (canc != null) {
				em.getTransaction().begin();
				em.remove(canc);
				em.getTransaction().commit();
			}

		} finally {
			// Cerramos la conexión.
			if (em != null) {
				em.close();
			}
		}
	}

}

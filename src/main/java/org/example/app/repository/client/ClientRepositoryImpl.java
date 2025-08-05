package org.example.app.repository.client;

import org.example.app.config.HibernateUtil;
import org.example.app.dto.client.ClientDtoRequest;
import org.example.app.entity.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class ClientRepositoryImpl implements ClientRepository {

    @Override
    public void save(ClientDtoRequest request) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            MutationQuery query = session.createMutationQuery(
                    "INSERT INTO Client (firstName, lastName, nickInstagram, " +
                            "location, departmentNovaPoshta, phone, orders)" +
                            " VALUES (:firstName, :lastName, :nickInstagram, " +
                            ":location, :departmentNovaPoshta, :phone, :orders)");
            query.setParameter("firstName", request.firstName());
            query.setParameter("lastName", request.lastName());
            query.setParameter("nickInstagram", request.nickInstagram());
            query.setParameter("location", request.location());
            query.setParameter("departmentNovaPoshta", request.departmentNovaPoshta());
            query.setParameter("phone", request.phone());
            query.setParameter("orders", request.orders());
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public Optional<List<Client>> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction;
            transaction = session.beginTransaction();
            List<Client> clientList =
                    session.createQuery("FROM Client", Client.class).list();
            transaction.commit();
            return Optional.of(clientList);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Client> getById(Long id) {
        Transaction transaction;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Client> query = session.createQuery(
                    "FROM Client WHERE id = :id", Client.class);
            query.setParameter("id", id);
            query.setMaxResults(1);
            Client client = query.uniqueResult();
            transaction.commit();
            return Optional.ofNullable(client);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public void update(Long id, ClientDtoRequest request) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            MutationQuery query = session.createMutationQuery(
                    "UPDATE Client SET firstName = :firstName, lastName = :lastName, " +
                            "nickInstagram = :nickInstagram, location = :location, " +
                            "departmentNovaPoshta = :departmentNovaPoshta, " +
                            "phone = :phone, orders = :orders " +
                            "WHERE id = :id");
            query.setParameter("firstName", request.firstName());
            query.setParameter("lastName", request.lastName());
            query.setParameter("nickInstagram", request.nickInstagram());
            query.setParameter("location", request.location());
            query.setParameter("departmentNovaPoshta", request.departmentNovaPoshta());
            query.setParameter("phone", request.phone());
            query.setParameter("orders", request.orders());
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public boolean deleteById(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            MutationQuery query = session.createMutationQuery(
                    "DELETE FROM Client WHERE id = :id"
            );
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    @Override
    public Optional<Client> getLastEntity() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query<Client> query =
                    session.createQuery("FROM Client ORDER BY id DESC", Client.class);
            query.setMaxResults(1);
            Client client = query.uniqueResult();
            transaction.commit();
            return Optional.of(client);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return Optional.empty();
        }
    }
}

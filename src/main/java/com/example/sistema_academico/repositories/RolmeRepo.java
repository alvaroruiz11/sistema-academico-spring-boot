package com.example.sistema_academico.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.sistema_academico.models.RolmeModel;
import com.example.sistema_academico.models.RolmePKModel;

import java.util.List;

/**
 * Repositorio para la entidad ROLME
 * Gestiona la relación entre Roles y Menús
 */
@Repository
public interface RolmeRepo extends JpaRepository<RolmeModel, RolmePKModel> {

  /**
   * Encuentra todos los menús asignados a un rol específico
   * 
   * @param codr Código del rol
   * @return Lista de relaciones ROLME
   */
  List<RolmeModel> findByCodr(Integer codr);

  /**
   * Encuentra todos los roles que tienen acceso a un menú específico
   * 
   * @param codm Código del menú
   * @return Lista de relaciones ROLME
   */
  List<RolmeModel> findByCodm(Integer codm);

  /**
   * Verifica si existe una relación entre un rol y un menú
   * 
   * @param codr Código del rol
   * @param codm Código del menú
   * @return true si existe la relación
   */
  boolean existsByCodrAndCodm(Integer codr, Integer codm);

  /**
   * Elimina todas las relaciones de un rol específico
   * 
   * @param codr Código del rol
   */
  void deleteByCodr(Integer codr);

  /**
   * Elimina todas las relaciones de un menú específico
   * 
   * @param codm Código del menú
   */
  void deleteByCodm(Integer codm);

  /**
   * Obtiene los menús NO asignados a un rol específico
   * Útil para la pantalla B8 donde se muestra qué menús faltan asignar
   */
  @Query("SELECT m FROM MenusModel m WHERE m.codm NOT IN " +
      "(SELECT r.codm FROM RolmeModel r WHERE r.codr = :codr) " +
      "AND m.estado = 1")
  List<Object[]> findMenusNoAsignadosPorRol(@Param("codr") Integer codr);

  /**
   * Obtiene los menús SI asignados a un rol específico
   */
  @Query("SELECT m FROM MenusModel m WHERE m.codm IN " +
      "(SELECT r.codm FROM RolmeModel r WHERE r.codr = :codr)")
  List<Object[]> findMenusAsignadosPorRol(@Param("codr") Integer codr);
}
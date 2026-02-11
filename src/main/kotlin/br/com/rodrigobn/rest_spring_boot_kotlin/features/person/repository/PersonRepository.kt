package br.com.rodrigobn.rest_spring_boot_kotlin.features.person.repository

import br.com.rodrigobn.rest_spring_boot_kotlin.features.person.model.Person
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PersonRepository : JpaRepository<Person, Long> {
    // Métodos customizados podem ser adicionados aqui futuramente
}
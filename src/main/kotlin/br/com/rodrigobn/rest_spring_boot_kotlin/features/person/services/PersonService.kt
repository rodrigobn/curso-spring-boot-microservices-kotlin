package br.com.rodrigobn.rest_spring_boot_kotlin.features.person.services

import br.com.rodrigobn.rest_spring_boot_kotlin.exceptions.ResourceNotFoundException
import br.com.rodrigobn.rest_spring_boot_kotlin.features.person.model.Person
import br.com.rodrigobn.rest_spring_boot_kotlin.features.person.repository.PersonRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.util.logging.Logger

@Service
class PersonService {

    @Autowired
    private lateinit var repository: PersonRepository

    private val logger = Logger.getLogger(PersonService::class.java.name)

    fun findAll(): List<Person> {
        logger.info("Finding Persons")
        return repository.findAll()
    }

    fun findById(id: Long): Person? {
        logger.info("Finding Person with ID $id")
        return repository.findById(id).orElseThrow {
            ResourceNotFoundException("Person with ID $id not found")
        }
    }

    fun create(person: Person): Person {
        logger.info("Creating one person with name ${person.firstName}")
        return repository.save(person)
    }

    fun update(person: Person): Person {
        val entity = repository.findById(person.id ?: -1)
            .orElseThrow { ResourceNotFoundException("Person with ID ${person.id} not found") }

        entity.firstName = person.firstName
        entity.lastName = person.lastName
        entity.address = person.address
        entity.gender = person.gender
        return repository.save(entity)
    }

    fun delete(id: Long) {
        logger.info("Deleting Person with ID $id")
        val entity = repository.findById(id).orElseThrow {
            ResourceNotFoundException("Person with ID $id not found")
        }
        repository.delete(entity)
    }
}
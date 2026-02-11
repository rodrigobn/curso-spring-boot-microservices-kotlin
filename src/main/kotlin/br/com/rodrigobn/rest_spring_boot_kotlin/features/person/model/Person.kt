package br.com.rodrigobn.rest_spring_boot_kotlin.features.person.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "person")
data class Person(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "first_name", length = 80, nullable = false)
    var firstName: String? = null,

    @Column(name = "last_name", nullable = false, length = 80)
    var lastName: String? = null,

    @Column(nullable = false, length = 100)
    var address: String? = null,

    @Column(nullable = false, length = 6)
    var gender: String? = null,
)

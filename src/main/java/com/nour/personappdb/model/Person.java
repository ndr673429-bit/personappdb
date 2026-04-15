/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nour.personappdb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String gender;

    public Person(){}
    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;}
    public Long getId(){
        return id;}
    public String getName(){
        return name;}
    public void setName(String name) {
        this.name = name;}
    public int getAge() {
        return age;}
    public void setAge(int age) {
        this.age = age;}
    public String getGender() {
        return gender;}
    public void setGender(String gender) {
        this.gender = gender;}
}
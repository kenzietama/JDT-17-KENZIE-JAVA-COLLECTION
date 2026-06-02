package com.indivaragroup.collection.set.sortedset.custom;

import java.util.TreeSet;

public class TestComparatorSet {
    public static void main(String[] args) {
        TreeSet<Person> people = new TreeSet<>(new PersonComparator());

        people.add(new Person("Budi", 25));
        people.add(new Person("Andi", 30));
        people.add(new Person("Citra", 22));

        people.forEach(p->System.out.println(p.getName()));
    }
}

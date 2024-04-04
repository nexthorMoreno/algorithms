package org.tharmony.algorithm.inter;


import java.util.Objects;

/**
 * Java hashCode() and equals() method are used in Hash table based implementations for storing and retrieving data
 *  We can also use Project Lombok to auto generate equals and hashCode
 *
 *  The phenomenon when two keys have same hash code is called hash collision
 *
 *if hashCode() is not implemented, we won’t be able to retrieve the value because HashMap use hash code to find
 * the bucket to look for the entry. If we only use hashCode() and don’t implement equals() then also value will
 * be not retrieved because equals() method will return false.
 *
 * It’s better to use immutable objects as Hash table key so that we can cache the hash code rather than calculating it on every call
 *
 */
public class Demo {
    private String name;
    private String id;

    private Demo() {
    }

    public Demo(String name) {
        this.name = name;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Demo demo = (Demo) o;
        return Objects.equals(name, demo.name) &&
                Objects.equals(id, demo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

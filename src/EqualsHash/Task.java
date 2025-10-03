package EqualsHash;

//equals / hashCode Переопределите эти методы в Task(id,name), чтобы new Task(1,"a").equals(new Task(1,"b")) было true. Покройте тестом.

import java.util.Objects;

public class Task {
    private Integer id;
    private String name;

    public Task(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Task)) {
            return false;
        } else {
            Task t = (Task) o;
            return this.id.equals(t.id);
        }
    }

    //не ясно как переопределять чтобы hash был равен или это не нужно??
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}

package Utils;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class BaseFields implements Serializable {

    private static int DBID = 1000;

    private int id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BaseFields(){
        id = ++DBID;
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return  "Id: " + id + " ";              
    }

}

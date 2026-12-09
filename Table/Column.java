package Table;

import java.io.Serializable;

public class Column implements Serializable{
        
    private String name;
    private DataType dataType;
    private boolean nullable;
    private boolean isPrimaryKey;

    public Column(String name, DataType dataType, boolean nullable, boolean isPrimaryKey){
        this.name = name;
        this.dataType = dataType;
        this.nullable = nullable;
        this.isPrimaryKey = isPrimaryKey;
    }

    
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    
    public void setDataType(DataType dataType) {
        this.dataType = dataType;
    }
    public DataType getDataType() {
        return dataType;
    }

    public void setNullable(boolean nullable) {
        this.nullable = nullable;
    }
    public String getNullable() {
        return nullable ? "Yes" : "No";
    }

    public void setPrimaryKey(boolean isPrimaryKey) {
        this.isPrimaryKey = isPrimaryKey;
    }
    public String getPrimaryKey() {
        return isPrimaryKey ? "Yes" : "No";
    }

    @Override
    public String toString() {
        return name + " " + dataType + " " + nullable + " " + isPrimaryKey;
    }
}

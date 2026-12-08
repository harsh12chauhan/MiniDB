package Table;

import java.util.ArrayList;
import java.util.List;

import Utils.BaseFields;

public class Table extends BaseFields{
    
    private String name;
    private List<Column> columns;

    public Table(String name){
        this.name = name;
        this.columns = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<Column> getColumns() {
        return columns;
    }

    public void setColumns(Column column) {
        this.columns.add(column);
    }

    @Override
    public String toString() {
        return name + "\n" + columns;
    }
}

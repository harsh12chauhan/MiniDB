package Table;

import java.util.ArrayList;
import java.util.List;

import Utils.BaseFields;

public class Table extends BaseFields{
    
    private String name;
    private List<Column> columns;
    private List<List<String>> rows;

    public Table(String name){
        this.name = name;
        this.columns = new ArrayList<>();
        this.rows = new ArrayList<>();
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

    public List<List<String>> getRows() {
        return rows;
    }
    public void setRows(List<String> row) {
        this.rows.add(row);
    }

    @Override
    public String toString() {
        return name + "\n" + columns + "\n" + rows;
    }
}

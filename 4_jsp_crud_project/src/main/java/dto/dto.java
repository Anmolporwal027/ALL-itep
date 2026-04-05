package dto;

import java.io.Serializable;
import java.sql.Date;

public class dto implements Serializable {
    private int habit_id;
    private String habit_name;
    private String description;
    private String category;
    private String frequency;
    private String priority; 
    private int count;       
    private Date createdat;
    private boolean isActive;

    
    public int getHabit_id() { return habit_id; }
    public void setHabit_id(int habit_id) { this.habit_id = habit_id; }
    
    public String getHabit_name() { return habit_name; }
    public void setHabit_name(String habit_name) { this.habit_name = habit_name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public Date getCreatedat() { return createdat; }
    public void setCreatedat(Date createdat) { this.createdat = createdat; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean isActive) { this.isActive = isActive; }
}
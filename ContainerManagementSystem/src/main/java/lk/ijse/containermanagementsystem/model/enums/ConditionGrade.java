package lk.ijse.containermanagementsystem.model.enums;

public enum ConditionGrade {
    NEW{
        @Override
        public String getName() {
            return "New";
        }        
    },
    
    ONE_TRIP{
        @Override
        public String getName() {
            return "One Trip";
        }        
    },
    
    MULTI_TRIP{
        @Override
        public String getName() {
            return "Multi Trip";
        }        
    };
    
    public abstract String getName();

    @Override
    public String toString() {
        return getName();
    }
    
    
}

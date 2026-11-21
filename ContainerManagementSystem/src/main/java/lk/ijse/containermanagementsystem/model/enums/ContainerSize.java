package lk.ijse.containermanagementsystem.model.enums;

public enum ContainerSize {
    
    TWENTY_FT{
        @Override
        public int getSize() {
            return 20;
        }
        
    },
    
    FORTY_FT{
        @Override
        public int getSize() {
            return 40;
        }
        
    },
    
    FORTY_FIVE_FT{
        @Override
        public int getSize() {
            return 45;
        }
        
    };
    
    public abstract int getSize();

    @Override
    public String toString() {
        return String.valueOf(getSize());
    }
    
    
}

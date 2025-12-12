package com.finance.manager.model;

public enum Category {
    // Income Categories
    SALARY("Salary", "💼"),
    FREELANCE("Freelance", "💻"),
    INVESTMENT("Investment", "📈"),
    GIFT("Gift", "🎁"),
    OTHER_INCOME("Other Income", "💰"),
    
    // Expense Categories
    FOOD("Food & Dining", "🍔"),
    TRANSPORTATION("Transportation", "🚗"),
    SHOPPING("Shopping", "🛍️"),
    ENTERTAINMENT("Entertainment", "🎬"),
    BILLS("Bills & Utilities", "📱"),
    HEALTHCARE("Healthcare", "🏥"),
    EDUCATION("Education", "📚"),
    TRAVEL("Travel", "✈️"),
    OTHER_EXPENSE("Other Expense", "📦");
    
    private final String displayName;
    private final String emoji;
    
    Category(String displayName, String emoji) {
        this.displayName = displayName;
        this.emoji = emoji;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getEmoji() {
        return emoji;
    }
}
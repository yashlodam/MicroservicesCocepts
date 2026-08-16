package com.cfs.dto;

public class FoodItemResponse {

    private Long id;
    private String title;
    private String description;
    private Long restaurantId;
    private int quantity;
    private boolean outOfStock;
    private FoodType foodType;
    private Long foodCategoryId;
    private String foodCategoryName;
    
    private RestaurantDto restaurantDto;
    
    

    public RestaurantDto getRestaurantDto() {
		return restaurantDto;
	}

	public void setRestaurantDto(RestaurantDto restaurantDto) {
		this.restaurantDto = restaurantDto;
	}

	public FoodItemResponse() {
    }

    

    public FoodItemResponse(Long id, String title, String description, Long restaurantId, int quantity,
			boolean outOfStock, FoodType foodType, Long foodCategoryId, String foodCategoryName) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.restaurantId = restaurantId;
		this.quantity = quantity;
		this.outOfStock = outOfStock;
		this.foodType = foodType;
		this.foodCategoryId = foodCategoryId;
		this.foodCategoryName = foodCategoryName;
		
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isOutOfStock() {
        return outOfStock;
    }

    public void setOutOfStock(boolean outOfStock) {
        this.outOfStock = outOfStock;
    }

    public FoodType getFoodType() {
        return foodType;
    }

    public void setFoodType(FoodType foodType) {
        this.foodType = foodType;
    }

    public Long getFoodCategoryId() {
        return foodCategoryId;
    }

    public void setFoodCategoryId(Long foodCategoryId) {
        this.foodCategoryId = foodCategoryId;
    }

    public String getFoodCategoryName() {
        return foodCategoryName;
    }

    public void setFoodCategoryName(String foodCategoryName) {
        this.foodCategoryName = foodCategoryName;
    }
}
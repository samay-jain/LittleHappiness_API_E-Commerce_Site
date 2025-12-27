package com.endava.littlehappiness.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.context.SecurityContextHolder;

import com.endava.littlehappiness.entities.Address;
import com.endava.littlehappiness.entities.CartItems;
import com.endava.littlehappiness.entities.Orders;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.UsersPrincipal;

@FunctionalInterface
public interface UserHelperServiceInterface {
	Users getUser();
	
    private static Optional<UsersPrincipal> getUsersPrincipalObject() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return switch (principal) {
            case UsersPrincipal usersPrincipal -> Optional.ofNullable(usersPrincipal);
            default -> Optional.empty();
        };
    }

    public static Users getUserObject() {
        Optional<UsersPrincipal> principal = getUsersPrincipalObject();
        return principal.map(UsersPrincipal::getUser).orElse(null);
    }
    
    default long getUserId() {
    	return getUser() != null ? getUser().getId() : 0;
	}
    
    default long getRetailerId() {
    	return getUser() != null? getUser().getRetailer().getId() : 0;
    }
    
    default long getUserCartId() {
    	return getUser() != null? getUser().getCart().getId() : 0;
    }
    
    default String getUserRole() {
    	return getUser().getRole();
    }
    
    default List<CartItems> getCartItems(){
    	return getUser().getCart().getCartItems();
    }
    
    default List<Orders> getOrdersList(){
    	return getUser().getOrders();
    }
    
    default List<Address> getAllAddressOfUser(){
    	return getUser().getAddresses();
    }
}

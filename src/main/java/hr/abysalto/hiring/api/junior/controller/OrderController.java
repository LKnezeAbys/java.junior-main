package hr.abysalto.hiring.api.junior.controller;

import hr.abysalto.hiring.api.junior.components.DatabaseInitializer;
import hr.abysalto.hiring.api.junior.manager.OrderManager;
import hr.abysalto.hiring.api.junior.model.Order;
import hr.abysalto.hiring.api.junior.model.OrderStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Orders", description = "for handling orders")
@RequestMapping("order")
@Controller
public class OrderController {
    @Autowired
    private OrderManager orderManager;
    @Autowired
    private DatabaseInitializer databaseInitializer;


    @Operation(summary = "Create a new order", responses = {
            @ApiResponse(description = "Created", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Order.class))),
            @ApiResponse(description = "Precondition failed", responseCode = "412", content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class))),
            @ApiResponse(description = "Error", responseCode = "500", content = @Content(mediaType = "application/json")) })
    @PostMapping("/save")    //PostMapping used to push data to localhost
    public ResponseEntity<?> save(@RequestBody Order order){
        if(!this.databaseInitializer.isDataInitialized()){
            return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED).contentType(MediaType.TEXT_PLAIN).body("Data not initialized");
        }
        try{
            return ResponseEntity.ok(this.orderManager.createOrder(order));
        } catch (Exception ex){
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @Operation(summary="Get order by ID", responses = {
            @ApiResponse(description = "Found", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Order.class))),
            @ApiResponse(description = "Not found", responseCode = "404", content = @Content(mediaType = "text/plain"))
    })
    @GetMapping("/orderID")
    public ResponseEntity<?> getOrderByID(@RequestParam(required = true) int orderID) {
        Order order = this.orderManager.getOrderByID(orderID);
        if(order == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }

    @Operation(summary = "Get and sort all orders", responses = {
            @ApiResponse(description = "Sorted", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Order.class))),
            @ApiResponse(description = "Precondition failed", responseCode = "412", content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class))),
            @ApiResponse(description = "Error", responseCode = "500", content = @Content(mediaType = "application/json")) })
    @GetMapping("/list")
    public ResponseEntity<?> list(@RequestParam(defaultValue = "totalPrice") String sortTotalPrice, @RequestParam(defaultValue = "ASC") Sort.Direction direction){  //@RequestParam is used to dodge throwing unnecessary errors if the value is not provided
        if(!this.databaseInitializer.isDataInitialized()){
            return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED).contentType(MediaType.TEXT_PLAIN).body("Data not initialized");
        }
        try{
            return ResponseEntity.ok(this.orderManager.getOrders(Sort.by(direction, sortTotalPrice)));
        } catch (Exception ex){
            return ResponseEntity.internalServerError().body(ex.getMessage());
        }
    }

    @Operation(summary = "Status update", responses = {
            @ApiResponse(description = "Updated", responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Order.class))),
            @ApiResponse(description = "Not found", responseCode = "404", content = @Content(mediaType = "text/plain")) })
    @PostMapping("/orderStatus")
    public ResponseEntity<?> updateStatus(int orderID, @RequestParam(required = true) OrderStatus status) {
        try {
            return ResponseEntity.ok(this.orderManager.updateStatus(orderID, status));
        } catch (java.util.NoSuchElementException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}


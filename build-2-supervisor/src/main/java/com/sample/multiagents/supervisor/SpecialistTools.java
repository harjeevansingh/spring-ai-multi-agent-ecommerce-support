package com.sample.multiagents.supervisor;

import com.sample.multiagents.specialists.OrdersAgent;
import com.sample.multiagents.specialists.ProductsAgent;
import com.sample.multiagents.specialists.ReturnsAgent;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Author: harjeevansingh
 */

@Component
public class SpecialistTools {

    private final OrdersAgent ordersAgent;
    private final ProductsAgent productsAgent;
    private final ReturnsAgent returnsAgent;

    public SpecialistTools(
            OrdersAgent ordersAgent,
            ProductsAgent productsAgent,
            ReturnsAgent returnsAgent
    ){
        this.ordersAgent = ordersAgent;
        this.productsAgent = productsAgent;
        this.returnsAgent = returnsAgent;
    }

    @Tool(description = "Ask the orders specialist about order status, tracking, shipping or delivery")
    public  String askOrdersAgent(@ToolParam(description = "The question, including the order id")  String question){
        return ordersAgent.answer(question);
    }

    @Tool(description = "Ask the returns specialist whether can item can be returned, or about refunds and cancellations")
    public  String askReturnsAgent(@ToolParam(description = "The question, including the order id")  String question){
        return ordersAgent.answer(question);
    }

    @Tool(description = "Ask the product specialist about product details, prices or stock")
    public  String askProductsAgent(@ToolParam(description = "The question, including the order id")  String question){
        return ordersAgent.answer(question);
    }
}

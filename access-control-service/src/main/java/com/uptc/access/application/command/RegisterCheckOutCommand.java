package com.uptc.access.application.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterCheckOutCommand {
    @TargetAggregateIdentifier
    private String accessId;
    private String employeeId;
}
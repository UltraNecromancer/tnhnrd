// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.application.usecase;

import com.quorumtrading.application.usecase.command.AuthenticateUserCommand;
import com.quorumtrading.model.entity.User;

public interface AuthenticateUserUseCase {
    User execute(AuthenticateUserCommand command);
}

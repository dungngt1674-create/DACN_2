//package com.example.codebase.codebase.service.impl;
//
//import com.example.codebase.codebase.entity.UserWallet;
//import com.example.codebase.codebase.repository.UserWalletRepository;
//import com.example.codebase.codebase.service.UserWalletService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//@RequiredArgsConstructor
//public class UserWalletServiceImpl implements UserWalletService {
//
//    private final UserWalletRepository userWalletRepository;
//
//    @Override
//    public List<UserWallet> getAllUserWallets() {
//        return userWalletRepository.findAll();
//    }
//
//    @Override
//    public Optional<UserWallet> getUserWalletById(Integer id) {
//        return userWalletRepository.findById(id);
//    }
//
//    @Override
//    public UserWallet createUserWallet(UserWallet userWallet) {
//        return userWalletRepository.save(userWallet);
//    }
//
//    @Override
//    public UserWallet updateUserWallet(Integer id, UserWallet userWallet) {
//        return userWalletRepository.findById(id)
//                .map(existing -> {
//                    existing.setUser(userWallet.getUser());
//                    existing.setWallet(userWallet.getWallet());
//                    return userWalletRepository.save(existing);
//                })
//                .orElseThrow(() -> new RuntimeException("UserWallet not found with id " + id));
//    }
//
//    @Override
//    public void deleteUserWallet(Integer id) {
//        userWalletRepository.deleteById(id);
//    }
//}

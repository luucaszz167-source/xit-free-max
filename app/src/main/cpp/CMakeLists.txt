cmake_minimum_required(VERSION 3.10.2)
project("ff_external")
add_library(ff_external SHARED native-lib.cpp)
find_library(log-lib log)
target_link_libraries(ff_external ${log-lib})


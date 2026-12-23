UNAME_S := $(shell uname -s)
CC ?= clang
ifeq ($(UNAME_S),Darwin)
LIB=libpanamamatrix.dylib
FLAGS=-O3 -Wall -Wextra -fPIC -dynamiclib
else
LIB=libpanamamatrix.so
FLAGS=-O3 -Wall -Wextra -fPIC -shared
endif
all: $(LIB)
$(LIB): panamamatrix.c
	$(CC) $(FLAGS) -o $(LIB) panamamatrix.c
clean:
	rm -f libpanamamatrix.dylib libpanamamatrix.so
.PHONY: all clean

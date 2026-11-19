#!/bin/bash

echo -n "Server username:"
read USERNAME

./gradlew build && scp ./jr.db $USERNAME@yp-top-gold.com:/tmp &&  scp ./build/libs/tjc-web-1.0.0.jar $USERNAME@yp-top-gold.com:/tmp && ssh $USERNAME@yp-top-gold.com -t "sudo /opt/tjc-web/update.sh" 

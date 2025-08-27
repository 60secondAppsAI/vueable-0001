<template> 


    <div>
        <div class="row card-container">
            <div class="col message-card" v-for="message in messages" :key="message.messageId">
                <div class="message-info">
                
                         <div class="message-image">
                            <img :src="require('@/assets/a01.png')" alt="Message image" class="message-img" />
                        </div>

        		<div class="message-name"><a :href="'#message/' +  message.messageId"  target="_blank" class="message-link">{{ message.content }}</a></div>
		  	        		<div class="message-detail">{{ message.sentDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        messages: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.message-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.message-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.message-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.message-info {
    margin-top: 0px;
}

.message-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.message-details p {
    margin-top: 0px;
    text-align: left;
}

.message-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.message-image {
	height: 200px;

}

.message-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  

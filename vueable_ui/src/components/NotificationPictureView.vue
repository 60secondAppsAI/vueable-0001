<template> 


    <div>
        <div class="row card-container">
            <div class="col notification-card" v-for="notification in notifications" :key="notification.notificationId">
                <div class="notification-info">
                
                         <div class="notification-image">
                            <img :src="require('@/assets/a01.png')" alt="Notification image" class="notification-img" />
                        </div>

        		<div class="notification-name"><a :href="'#notification/' +  notification.notificationId"  target="_blank" class="notification-link">{{ notification.content }}</a></div>
		  	        		<div class="notification-detail">{{ notification.viewed }}</div>
	        		<div class="notification-detail">{{ notification.createdDate }}</div>
	  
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
        notifications: Array,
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

.notification-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.notification-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.notification-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.notification-info {
    margin-top: 0px;
}

.notification-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.notification-details p {
    margin-top: 0px;
    text-align: left;
}

.notification-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.notification-image {
	height: 200px;

}

.notification-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
